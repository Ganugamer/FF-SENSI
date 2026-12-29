package com.example.ui

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Logout
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.R
import com.example.data.PhoneBrand
import com.example.data.PhoneCatalog
import com.example.ui.components.CustomPhoneOptionCard
import com.example.ui.components.DeviceOptionRow
import com.example.ui.components.DeviceSearchHeader
import com.example.ui.components.HeroBanner
import com.example.ui.components.LoginScreen
import com.example.ui.components.NoModelsFoundCard
import com.example.ui.components.RamSelectorSection
import com.example.ui.components.SelectedDeviceBanner
import com.example.ui.components.SensitivityResultsSection
import com.example.ui.components.StepProgressIndicator
import com.example.ui.theme.BorderSubtle
import com.example.ui.theme.ElectricYellow
import com.example.ui.theme.NeonOrange
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SurfaceDark
import com.example.ui.theme.SurfaceElevated
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun SensitivityFinderScreen(
    viewModel: MainViewModel = viewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    AnimatedContent(
        targetState = state.isLoggedIn,
        transitionSpec = {
            fadeIn(tween(180)) togetherWith fadeOut(tween(140))
        },
        label = "auth_gate",
    ) { loggedIn ->
        if (!loggedIn) {
            LoginScreen(
                username = state.loginUsername,
                password = state.loginPassword,
                showError = state.loginError,
                onUsernameChanged = viewModel::onLoginUsernameChanged,
                onPasswordChanged = viewModel::onLoginPasswordChanged,
                onLoginClick = viewModel::onLoginSubmit,
            )
        } else {
            UnlockedSensitivityFinder(
                state = state,
                viewModel = viewModel,
            )
        }
    }
}

@Composable
private fun UnlockedSensitivityFinder(
    state: MainUiState,
    viewModel: MainViewModel,
) {
    val listState = rememberLazyListState()
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()
    val context = LocalContext.current
    val focusManager = LocalFocusManager.current
    val haptic = LocalHapticFeedback.current

    // Step backward cleanly on system Back gesture/button
    BackHandler(enabled = state.activeStep > 1) {
        viewModel.onBackStep()
    }

    // Automatically scroll up smoothly when selecting a device so Step 2 (RAM) is immediately in view
    LaunchedEffect(state.selectedDevice?.id) {
        if (state.selectedDevice != null) {
            listState.animateScrollToItem(0)
        }
    }

    // Reset copy button badge after 2 seconds
    LaunchedEffect(state.copyFeedbackActive) {
        if (state.copyFeedbackActive) {
            delay(2000)
            viewModel.setCopyFeedbackActive(false)
        }
    }

    val nonCustomDevices = remember(state.filteredDevices) {
        state.filteredDevices.filter { !it.isCustom }
    }

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianBg),
        containerColor = ObsidianBg,
        contentWindowInsets = WindowInsets.safeDrawing,
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState) { data ->
                Snackbar(
                    snackbarData = data,
                    containerColor = SurfaceElevated,
                    contentColor = TextPrimary,
                    actionColor = SuccessGreen,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.padding(bottom = 8.dp),
                )
            }
        },
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .drawBehind {
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                NeonOrange.copy(alpha = 0.14f),
                                ObsidianBg.copy(alpha = 0f),
                            ),
                            center = Offset(size.width * 0.9f, size.height * 0.06f),
                            radius = size.width * 0.85f,
                        ),
                        center = Offset(size.width * 0.9f, size.height * 0.06f),
                        radius = size.width * 0.85f,
                    )
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                ElectricYellow.copy(alpha = 0.07f),
                                ObsidianBg.copy(alpha = 0f),
                            ),
                            center = Offset(size.width * 0.1f, size.height * 0.88f),
                            radius = size.width * 0.7f,
                        ),
                        center = Offset(size.width * 0.1f, size.height * 0.88f),
                        radius = size.width * 0.7f,
                    )
                }
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter,
        ) {
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 600.dp),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                // Top session bar with signed-in username and Logout button
                item(key = "session_bar") {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.VerifiedUser,
                                contentDescription = null,
                                tint = SuccessGreen,
                                modifier = Modifier.size(16.dp),
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = state.loginUsername.ifBlank { "Player" },
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                ),
                                color = TextSecondary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }

                        Surface(
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("logout_button"),
                            shape = RoundedCornerShape(50),
                            color = SurfaceDark,
                            border = BorderStroke(1.dp, BorderSubtle),
                            onClick = viewModel::onLogout,
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.Logout,
                                    contentDescription = stringResource(R.string.logout_button),
                                    tint = NeonOrange,
                                    modifier = Modifier.size(15.dp),
                                )
                                Spacer(modifier = Modifier.width(5.dp))
                                Text(
                                    text = stringResource(R.string.logout_button),
                                    style = MaterialTheme.typography.labelLarge.copy(fontSize = 12.sp),
                                    color = TextPrimary,
                                )
                            }
                        }
                    }
                }

                // Hero banner
                item(key = "hero_banner") {
                    HeroBanner()
                }

                // Step progress bar
                item(key = "stepper") {
                    StepProgressIndicator(
                        activeStep = state.activeStep,
                        hasDevice = state.selectedDevice != null,
                        hasRam = state.selectedRam != null,
                        modifier = Modifier.padding(vertical = 2.dp),
                    )
                }

                // Step 1: Device Search & Lazy List OR Selected Device Banner
                if (state.selectedDevice == null) {
                    item(key = "device_search_header") {
                        DeviceSearchHeader(
                            searchQuery = state.searchQuery,
                            selectedBrandFilter = state.selectedBrandFilter,
                            onSearchQueryChanged = viewModel::onSearchQueryChanged,
                            onBrandFilterSelected = viewModel::onBrandFilterSelected,
                            modifier = Modifier.padding(top = 6.dp, bottom = 2.dp),
                        )
                    }

                    if (nonCustomDevices.isEmpty() && state.selectedBrandFilter != PhoneBrand.CUSTOM) {
                        item(key = "no_models_found") {
                            NoModelsFoundCard()
                        }
                    } else {
                        items(
                            items = nonCustomDevices,
                            key = { it.id },
                        ) { device ->
                            DeviceOptionRow(
                                device = device,
                                onClick = {
                                    focusManager.clearFocus()
                                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                    viewModel.onDeviceSelected(device)
                                },
                            )
                        }
                    }

                    item(key = "custom_phone_option") {
                        CustomPhoneOptionCard(
                            onClick = {
                                focusManager.clearFocus()
                                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                viewModel.onDeviceSelected(PhoneCatalog.customDevice)
                            },
                            modifier = Modifier.padding(top = 2.dp, bottom = 12.dp),
                        )
                    }
                } else {
                    item(key = "selected_device_banner") {
                        SelectedDeviceBanner(
                            device = state.selectedDevice,
                            customPhoneName = state.customPhoneName,
                            onCustomPhoneNameChanged = viewModel::onCustomPhoneNameChanged,
                            onChangeDevice = viewModel::onChangeDevice,
                            modifier = Modifier.padding(top = 4.dp),
                        )
                    }

                    // Step 2: RAM Selection
                    item(key = "ram_selector") {
                        AnimatedVisibility(
                            visible = true,
                            enter = expandVertically(
                                animationSpec = spring(dampingRatio = 0.82f, stiffness = 360f),
                            ) + fadeIn(),
                        ) {
                            RamSelectorSection(
                                selectedRam = state.selectedRam,
                                onRamSelected = { ram ->
                                    viewModel.onRamSelected(ram)
                                    coroutineScope.launch {
                                        delay(180)
                                        listState.animateScrollToItem(index = 4)
                                    }
                                },
                                modifier = Modifier.padding(top = 8.dp),
                            )
                        }
                    }

                    // Step 3: Sensitivity Results
                    item(key = "results_section") {
                        AnimatedVisibility(
                            visible = state.result != null,
                            enter = expandVertically(
                                animationSpec = spring(dampingRatio = 0.82f, stiffness = 320f),
                            ) + fadeIn(),
                            exit = shrinkVertically() + fadeOut(),
                        ) {
                            state.result?.let { result ->
                                SensitivityResultsSection(
                                    result = result,
                                    selectedPlaystyle = state.selectedPlaystyle,
                                    copyFeedbackActive = state.copyFeedbackActive,
                                    onPlaystyleSelected = viewModel::onPlaystyleSelected,
                                    onCopyClick = {
                                        copyToClipboard(context, result.toClipboardText())
                                        viewModel.setCopyFeedbackActive(true)
                                        coroutineScope.launch {
                                            snackbarHostState.currentSnackbarData?.dismiss()
                                            snackbarHostState.showSnackbar(
                                                message = context.getString(R.string.copied_snackbar),
                                                duration = SnackbarDuration.Short,
                                            )
                                        }
                                    },
                                    onResetClick = {
                                        viewModel.onResetAll()
                                        coroutineScope.launch {
                                            listState.animateScrollToItem(0)
                                        }
                                    },
                                    modifier = Modifier.padding(top = 12.dp, bottom = 16.dp),
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun copyToClipboard(context: Context, text: String) {
    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
    val clip = ClipData.newPlainText("Free Fire Sensitivity Settings", text)
    clipboard?.setPrimaryClip(clip)
}
