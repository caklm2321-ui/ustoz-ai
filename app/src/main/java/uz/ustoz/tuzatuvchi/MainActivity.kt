package uz.ustoz.tuzatuvchi

import android.content.Context
import android.net.Uri
import android.os.Bundle
import android.provider.OpenableColumns
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.FileProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.flow.collectLatest
import uz.ustoz.tuzatuvchi.ui.UiEvent
import uz.ustoz.tuzatuvchi.ui.UstozViewModel
import uz.ustoz.tuzatuvchi.ui.components.HeaderHero
import uz.ustoz.tuzatuvchi.ui.components.OrderConfirmationDialog
import uz.ustoz.tuzatuvchi.ui.components.Step1InputCard
import uz.ustoz.tuzatuvchi.ui.components.Step2AnalysisCard
import uz.ustoz.tuzatuvchi.ui.components.Step3SolutionCard
import uz.ustoz.tuzatuvchi.ui.components.StepperBar
import uz.ustoz.tuzatuvchi.ui.theme.BgSlate
import uz.ustoz.tuzatuvchi.ui.theme.EmeraldDark
import uz.ustoz.tuzatuvchi.ui.theme.MutedText
import uz.ustoz.tuzatuvchi.ui.theme.Navy
import uz.ustoz.tuzatuvchi.ui.theme.UstozTuzatuvchiTheme
import uz.ustoz.tuzatuvchi.ui.theme.White
import java.io.File

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT)
        )
        super.onCreate(savedInstanceState)
        setContent {
            UstozTuzatuvchiTheme {
                UstozApp()
            }
        }
    }
}

@Composable
private fun UstozApp(
    viewModel: UstozViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }
    val listState = rememberLazyListState()

    var pendingCameraUri by remember { mutableStateOf<Uri?>(null) }
    var pendingCameraFileName by remember { mutableStateOf("") }

    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { success ->
        val uri = pendingCameraUri
        if (success && uri != null) {
            val size = queryUriSize(context, uri)
            viewModel.onImagePicked(uri, pendingCameraFileName, size)
        }
    }

    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            val name = queryUriFileName(context, uri)
            val size = queryUriSize(context, uri)
            viewModel.onImagePicked(uri, name, size)
        }
    }

    LaunchedEffect(viewModel) {
        viewModel.events.collectLatest { event ->
            when (event) {
                is UiEvent.ShowMessage -> {
                    snackbarHostState.currentSnackbarData?.dismiss()
                    snackbarHostState.showSnackbar(
                        message = event.text,
                        duration = SnackbarDuration.Short
                    )
                }
                UiEvent.ScrollToStep2 -> {
                    kotlinx.coroutines.delay(80)
                    listState.animateScrollToItem(index = 3)
                }
                UiEvent.ScrollToTop -> {
                    listState.animateScrollToItem(index = 0)
                }
            }
        }
    }

    BackHandler(enabled = state.orderConfirmation != null || state.diagnosisResult != null || state.isAnalyzing) {
        if (state.orderConfirmation != null) {
            viewModel.dismissOrderModal()
        } else {
            viewModel.resetToStep1()
        }
    }

    Scaffold(
        containerColor = BgSlate,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        snackbarHost = {
            SnackbarHost(
                hostState = snackbarHostState,
                modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars)
            ) { data ->
                Snackbar(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                    shape = RoundedCornerShape(14.dp),
                    containerColor = Navy,
                    contentColor = White
                ) {
                    Text(
                        text = data.visuals.message,
                        fontSize = 13.5.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    ) { innerPadding ->
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .background(BgSlate)
                .padding(innerPadding),
            contentPadding = PaddingValues(bottom = 28.dp)
        ) {
            item(key = "header") {
                HeaderHero(
                    stats = state.stats,
                    previousStats = state.previousStats,
                    animTrigger = state.statsAnimTrigger,
                    activeDelta = state.activeDelta
                )
            }

            item(key = "stepper") {
                CenteredContentBox {
                    StepperBar(
                        activeStep = state.activeStep,
                        modifier = Modifier.padding(top = 18.dp, bottom = 14.dp)
                    )
                }
            }

            item(key = "step1") {
                CenteredContentBox {
                    Step1InputCard(
                        state = state,
                        onTakePhoto = {
                            val created = createTempCameraUri(context)
                            if (created != null) {
                                pendingCameraUri = created.first
                                pendingCameraFileName = created.second
                                try {
                                    cameraLauncher.launch(created.first)
                                } catch (_: Exception) {
                                    viewModel.emitMessage(context.getString(R.string.err_camera_unavailable))
                                }
                            } else {
                                viewModel.emitMessage(context.getString(R.string.err_camera_unavailable))
                            }
                        },
                        onPickGallery = {
                            galleryLauncher.launch(
                                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                            )
                        },
                        onClearMedia = { viewModel.clearMedia() },
                        onSelectSample = { viewModel.onSampleSelected(it) },
                        onDescriptionChanged = { viewModel.onDescriptionChanged(it) },
                        onChipClicked = { viewModel.onChipClicked(it) },
                        onCategorySelected = { viewModel.onCategorySelected(it) },
                        onAnalyze = { viewModel.analyze() }
                    )
                }
            }

            if (state.isAnalyzing || state.diagnosisResult != null) {
                item(key = "step2") {
                    CenteredContentBox {
                        Step2AnalysisCard(
                            state = state,
                            modifier = Modifier.padding(top = 16.dp)
                        )
                    }
                }
            }

            if (state.showStep3 && state.diagnosisResult != null) {
                item(key = "step3") {
                    CenteredContentBox {
                        Step3SolutionCard(
                            state = state,
                            onSelectTab = { viewModel.selectTab(it) },
                            onSelectCity = { viewModel.selectCity(it) },
                            onOrderMaster = { viewModel.orderMaster(it) },
                            onReset = { viewModel.resetToStep1() },
                            modifier = Modifier.padding(top = 16.dp)
                        )
                    }
                }
            }

            item(key = "footer") {
                CenteredContentBox {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .windowInsetsPadding(WindowInsets.navigationBars)
                            .padding(top = 24.dp, bottom = 8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = buildAnnotatedString {
                                append("© 2026 ")
                                withStyle(SpanStyle(color = EmeraldDark, fontWeight = FontWeight.Bold)) {
                                    append("Ustoz-Tuzatuvchi")
                                }
                                append(" · Har bir tuzatilgan buyum — tabiatga qaytgan nafas 🌱")
                            },
                            color = MutedText,
                            fontSize = 12.5.sp,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }
    }

    val confirmation = state.orderConfirmation
    if (confirmation != null) {
        OrderConfirmationDialog(
            confirmation = confirmation,
            onDismiss = { viewModel.dismissOrderModal() }
        )
    }
}

@Composable
private fun CenteredContentBox(
    content: @Composable () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 1120.dp)
        ) {
            content()
        }
    }
}

private fun createTempCameraUri(context: Context): Pair<Uri, String>? {
    return try {
        val dir = File(context.cacheDir, "photos")
        if (!dir.exists()) dir.mkdirs()
        val photo = File.createTempFile("buyum_", ".jpg", dir)
        val uri = FileProvider.getUriForFile(context, "${context.packageName}.files", photo)
        uri to photo.name
    } catch (_: Exception) {
        null
    }
}

private fun queryUriFileName(context: Context, uri: Uri): String {
    return try {
        context.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use { cursor ->
            if (cursor.moveToFirst()) {
                val idx = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                if (idx >= 0) return cursor.getString(idx) ?: ""
            }
        }
        uri.lastPathSegment ?: ""
    } catch (_: Exception) {
        ""
    }
}

private fun queryUriSize(context: Context, uri: Uri): Int {
    return try {
        context.contentResolver.query(uri, arrayOf(OpenableColumns.SIZE), null, null, null)?.use { cursor ->
            if (cursor.moveToFirst()) {
                val idx = cursor.getColumnIndex(OpenableColumns.SIZE)
                if (idx >= 0) return cursor.getInt(idx)
            }
        }
        1024
    } catch (_: Exception) {
        1024
    }
}
