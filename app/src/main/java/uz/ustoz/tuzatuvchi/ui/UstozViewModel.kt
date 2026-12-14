package uz.ustoz.tuzatuvchi.ui

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import uz.ustoz.tuzatuvchi.data.DiagnosisResult
import uz.ustoz.tuzatuvchi.data.GlobalStats
import uz.ustoz.tuzatuvchi.data.KnowledgeBase
import uz.ustoz.tuzatuvchi.data.MasterCardData
import uz.ustoz.tuzatuvchi.data.OrderConfirmation
import uz.ustoz.tuzatuvchi.data.Step3Tab
import uz.ustoz.tuzatuvchi.domain.DiagnosisEngine
import kotlin.random.Random

data class StatsDelta(
    val id: Long,
    val itemsText: String,
    val wasteText: String,
    val moneyText: String
)

data class UstozUiState(
    val stats: GlobalStats = GlobalStats(),
    val previousStats: GlobalStats = GlobalStats(),
    val statsAnimTrigger: Long = 0L,
    val activeDelta: StatsDelta? = null,
    val activeStep: Int = 1,
    val selectedImageUri: Uri? = null,
    val imageFileName: String = "",
    val imageSeedLength: Int = 0,
    val selectedSampleIndex: Int? = null,
    val description: String = "",
    val selectedCategoryId: String = "auto",
    val isAnalyzing: Boolean = false,
    val scanStepIndex: Int = 0,
    val scanProgress: Float = 0f,
    val diagnosisResult: DiagnosisResult? = null,
    val showStep3: Boolean = false,
    val activeTab: Step3Tab = Step3Tab.MASTERS,
    val selectedCity: String = KnowledgeBase.CITIES.first(),
    val masters: List<MasterCardData> = emptyList(),
    val orderedMasterIndices: Set<Int> = emptySet(),
    val orderConfirmation: OrderConfirmation? = null,
    val shakeCounter: Int = 0
)

sealed interface UiEvent {
    data class ShowMessage(val text: String) : UiEvent
    data object ScrollToStep2 : UiEvent
    data object ScrollToTop : UiEvent
}

class UstozViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(UstozUiState())
    val uiState: StateFlow<UstozUiState> = _uiState.asStateFlow()

    private val _events = MutableSharedFlow<UiEvent>(extraBufferCapacity = 16)
    val events = _events.asSharedFlow()

    private var analyzeJob: Job? = null
    private var deltaJob: Job? = null

    fun onDescriptionChanged(text: String) {
        _uiState.update { it.copy(description = text) }
    }

    fun onCategorySelected(categoryId: String) {
        _uiState.update { it.copy(selectedCategoryId = categoryId) }
    }

    fun onSampleSelected(index: Int) {
        val sample = KnowledgeBase.SAMPLES.getOrNull(index) ?: return
        _uiState.update {
            it.copy(
                selectedSampleIndex = index,
                selectedImageUri = null,
                imageFileName = "",
                imageSeedLength = 0,
                description = sample.text,
                selectedCategoryId = "auto"
            )
        }
        _events.tryEmit(UiEvent.ShowMessage("✅ Demo namuna yuklandi: ${sample.title}"))
    }

    fun onChipClicked(chipText: String) {
        val cleaned = chipText.replaceFirst(Regex("^\\S+\\s"), "") + "."
        _uiState.update {
            it.copy(
                selectedSampleIndex = null,
                description = cleaned
            )
        }
    }

    fun onImagePicked(uri: Uri, fileName: String, seedSize: Int) {
        _uiState.update {
            it.copy(
                selectedImageUri = uri,
                imageFileName = fileName,
                imageSeedLength = seedSize,
                selectedSampleIndex = null
            )
        }
        _events.tryEmit(UiEvent.ShowMessage("📸 Rasm yuklandi. Endi muammoni qisqa yozing — tashxis aniqroq bo‘ladi"))
    }

    fun clearMedia() {
        _uiState.update {
            it.copy(
                selectedImageUri = null,
                imageFileName = "",
                imageSeedLength = 0,
                selectedSampleIndex = null
            )
        }
    }

    fun emitMessage(text: String) {
        _events.tryEmit(UiEvent.ShowMessage(text))
    }

    fun analyze() {
        val current = _uiState.value
        if (current.isAnalyzing) return

        val hasInput = current.description.trim().isNotEmpty() ||
            current.selectedImageUri != null ||
            current.selectedSampleIndex != null ||
            current.selectedCategoryId != "auto"

        if (!hasInput) {
            _uiState.update { it.copy(shakeCounter = it.shakeCounter + 1) }
            _events.tryEmit(UiEvent.ShowMessage("⚠️ Rasm yuklang, demo namunani tanlang yoki muammoni yozing"))
            return
        }

        val result = DiagnosisEngine.diagnose(
            description = current.description,
            selectedCategoryId = current.selectedCategoryId,
            fileName = current.imageFileName,
            imageSeedLength = current.imageSeedLength,
            currentEcoTotal = current.stats.myEcoPoints
        )

        analyzeJob?.cancel()
        analyzeJob = viewModelScope.launch {
            _uiState.update {
                it.copy(
                    activeStep = 2,
                    isAnalyzing = true,
                    scanStepIndex = 0,
                    scanProgress = 0.05f,
                    diagnosisResult = result,
                    showStep3 = false,
                    orderedMasterIndices = emptySet()
                )
            }
            _events.tryEmit(UiEvent.ScrollToStep2)

            val totalMs = 1500L
            val tickMs = 50L
            val steps = (totalMs / tickMs).toInt()
            for (i in 1..steps) {
                delay(tickMs)
                val progress = i.toFloat() / steps.toFloat()
                val stepIdx = when {
                    i * tickMs < 375L -> 0
                    i * tickMs < 750L -> 1
                    i * tickMs < 1125L -> 2
                    else -> 3
                }
                _uiState.update {
                    it.copy(
                        scanProgress = progress,
                        scanStepIndex = stepIdx
                    )
                }
            }

            val oldStats = _uiState.value.stats
            val newStats = GlobalStats(
                itemsFixed = oldStats.itemsFixed + 1,
                wasteKg = oldStats.wasteKg + result.wasteKg,
                moneySavedUzs = oldStats.moneySavedUzs + result.savings,
                myEcoPoints = oldStats.myEcoPoints + result.ecoPoints
            )
            val masters = DiagnosisEngine.buildMasters(result, _uiState.value.selectedCity)
            val deltaId = System.currentTimeMillis()
            val delta = StatsDelta(
                id = deltaId,
                itemsText = "+1",
                wasteText = "+${DiagnosisEngine.trimDecimal(result.wasteKg, 2)} kg",
                moneyText = "+${DiagnosisEngine.groupNumber(result.savings)}"
            )

            _uiState.update {
                it.copy(
                    isAnalyzing = false,
                    scanStepIndex = 4,
                    scanProgress = 1f,
                    previousStats = oldStats,
                    stats = newStats,
                    statsAnimTrigger = deltaId,
                    activeDelta = delta,
                    masters = masters,
                    activeTab = Step3Tab.MASTERS
                )
            }

            deltaJob?.cancel()
            deltaJob = viewModelScope.launch {
                delay(1800L)
                _uiState.update { state ->
                    if (state.activeDelta?.id == deltaId) state.copy(activeDelta = null) else state
                }
            }

            delay(500L)
            _uiState.update {
                it.copy(
                    activeStep = 3,
                    showStep3 = true
                )
            }
        }
    }

    fun selectTab(tab: Step3Tab) {
        _uiState.update { it.copy(activeTab = tab) }
    }

    fun selectCity(city: String) {
        val result = _uiState.value.diagnosisResult
        val updatedMasters = if (result != null) {
            DiagnosisEngine.buildMasters(result, city)
        } else {
            emptyList()
        }
        _uiState.update {
            it.copy(
                selectedCity = city,
                masters = updatedMasters
            )
        }
    }

    fun orderMaster(master: MasterCardData) {
        val result = _uiState.value.diagnosisResult ?: return
        val orderNum = "UT-${1000 + Random.nextInt(9000)}"
        val confirmation = OrderConfirmation(
            orderId = orderNum,
            masterName = master.name,
            masterRole = master.role,
            itemName = result.item.name,
            estimatedPrice = master.priceUzs,
            savedMoney = result.newPrice - master.priceUzs
        )
        _uiState.update {
            it.copy(
                orderedMasterIndices = it.orderedMasterIndices + master.index,
                orderConfirmation = confirmation
            )
        }
    }

    fun dismissOrderModal() {
        _uiState.update { it.copy(orderConfirmation = null) }
        _events.tryEmit(UiEvent.ShowMessage("📞 Usta tez orada qo‘ng‘iroq qiladi. Rahmat!"))
    }

    fun resetToStep1() {
        analyzeJob?.cancel()
        _uiState.update {
            it.copy(
                activeStep = 1,
                selectedImageUri = null,
                imageFileName = "",
                imageSeedLength = 0,
                selectedSampleIndex = null,
                description = "",
                selectedCategoryId = "auto",
                isAnalyzing = false,
                diagnosisResult = null,
                showStep3 = false,
                orderedMasterIndices = emptySet(),
                orderConfirmation = null
            )
        }
        _events.tryEmit(UiEvent.ScrollToTop)
    }
}
