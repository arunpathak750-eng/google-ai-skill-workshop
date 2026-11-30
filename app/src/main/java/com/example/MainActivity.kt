package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.AppTab
import com.example.ui.QuickResolveViewModel
import com.example.ui.components.QuickResolveBottomNav
import com.example.ui.components.QuickResolveNavRail
import com.example.ui.components.QuickResolveTopHeader
import com.example.ui.screens.ActiveResolutionChatScreen
import com.example.ui.screens.FastLaunchHomeScreen
import com.example.ui.screens.KnowledgeGuidesScreen
import com.example.ui.screens.TicketDetailsHandoffScreen
import com.example.ui.screens.TicketsHistoryScreen
import com.example.ui.theme.QuickResolveTheme
import com.example.ui.theme.SlateBackground

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            QuickResolveTheme {
                QuickResolveApp()
            }
        }
    }
}

@Composable
fun QuickResolveApp(
    viewModel: QuickResolveViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia(),
    ) { uri ->
        if (uri != null) {
            viewModel.setPendingAttachment(uri.toString())
        }
    }

    val launchPhotoPicker = {
        photoPickerLauncher.launch(
            PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly),
        )
    }

    LaunchedEffect(uiState.bannerToast) {
        val message = uiState.bannerToast
        if (message != null) {
            snackbarHostState.showSnackbar(message)
            viewModel.clearToast()
        }
    }

    if (uiState.activeTab != AppTab.ACTIONS && !uiState.showTicketDetailsHandoff) {
        BackHandler {
            viewModel.selectTab(AppTab.ACTIONS)
        }
    }

    AnimatedContent(
        targetState = uiState.showTicketDetailsHandoff,
        transitionSpec = { fadeIn() togetherWith fadeOut() },
        label = "rootStackTransition",
    ) { showHandoff ->
        if (showHandoff) {
            Scaffold(
                containerColor = SlateBackground,
                contentWindowInsets = WindowInsets(0, 0, 0, 0),
                snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
                modifier = Modifier
                    .fillMaxSize()
                    .imePadding(),
            ) { innerPadding ->
                TicketDetailsHandoffScreen(
                    planOptions = viewModel.planOptions,
                    selectedPlanId = uiState.selectedPlanId,
                    confirmedPlanMessage = uiState.confirmedPlanMessage,
                    handoffStatus = uiState.handoffStatus,
                    scheduledCallbackSlot = uiState.scheduledCallbackSlot,
                    isVoiceListening = uiState.isVoiceListening,
                    onBackClick = viewModel::closeTicketDetailsHandoff,
                    onSelectPlan = viewModel::selectPlan,
                    onConfirmPlan = viewModel::confirmPlanAction,
                    onTriggerHandoff = viewModel::triggerHumanHandoff,
                    onScheduleCallback = viewModel::scheduleCallback,
                    onVoiceClick = viewModel::toggleVoiceListening,
                    onSendCustomQuery = { query -> viewModel.sendQuery(query, navigateToAssistant = true) },
                    modifier = Modifier.padding(innerPadding),
                )
            }
        } else {
            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                val useNavRail = maxWidth >= 720.dp

                val currentSubtitle = when (uiState.activeTab) {
                    AppTab.ACTIONS -> stringResource(R.string.subtitle_actions)
                    AppTab.ASSISTANT -> stringResource(R.string.subtitle_assistant)
                    AppTab.TICKETS -> stringResource(R.string.subtitle_tickets)
                    AppTab.GUIDES -> stringResource(R.string.subtitle_guides)
                }

                Scaffold(
                    containerColor = SlateBackground,
                    contentWindowInsets = WindowInsets(0, 0, 0, 0),
                    snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
                    topBar = {
                        QuickResolveTopHeader(
                            title = stringResource(R.string.app_name),
                            subtitle = currentSubtitle,
                            onAvatarClick = {
                                viewModel.showToast("Signed in as Demo Member • Priority Support")
                            },
                        )
                    },
                    bottomBar = {
                        if (!useNavRail) {
                            QuickResolveBottomNav(
                                activeTab = uiState.activeTab,
                                onTabSelected = viewModel::selectTab,
                            )
                        }
                    },
                    modifier = Modifier
                        .fillMaxSize()
                        .imePadding(),
                ) { innerPadding ->
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                    ) {
                        if (useNavRail) {
                            QuickResolveNavRail(
                                activeTab = uiState.activeTab,
                                onTabSelected = viewModel::selectTab,
                            )
                        }

                        Box(modifier = Modifier.weight(1f)) {
                            AnimatedContent(
                                targetState = uiState.activeTab,
                                transitionSpec = { fadeIn() togetherWith fadeOut() },
                                label = "tabTransition",
                            ) { tab ->
                                when (tab) {
                                    AppTab.ACTIONS -> FastLaunchHomeScreen(
                                        isVoiceListening = uiState.isVoiceListening,
                                        hasPendingAttachment = uiState.pendingAttachmentUri != null,
                                        onHistoryClick = { viewModel.selectTab(AppTab.TICKETS) },
                                        onResumeOrderClick = viewModel::openOrderResolutionInChat,
                                        onQuickActionClick = { query ->
                                            if (query.startsWith("Where is my order")) {
                                                viewModel.openOrderResolutionInChat()
                                            } else {
                                                viewModel.sendQuery(query, navigateToAssistant = true)
                                            }
                                        },
                                        onBillingHelpClick = viewModel::openTicketDetailsHandoff,
                                        onTopicClick = { query ->
                                            viewModel.sendQuery(query, navigateToAssistant = true)
                                        },
                                        onGuaranteedBannerClick = viewModel::openTicketDetailsHandoff,
                                        onAttachClick = launchPhotoPicker,
                                        onVoiceClick = viewModel::toggleVoiceListening,
                                        onSubmitQuery = { query ->
                                            viewModel.sendQuery(query, navigateToAssistant = true)
                                        },
                                    )

                                    AppTab.ASSISTANT -> ActiveResolutionChatScreen(
                                        messages = uiState.messages,
                                        isAiThinking = uiState.isAiThinking,
                                        isPlaceholderAiMode = uiState.isPlaceholderAiMode,
                                        showPredictiveTip = uiState.showPredictiveTip,
                                        isVoiceListening = uiState.isVoiceListening,
                                        hasPendingAttachment = uiState.pendingAttachmentUri != null,
                                        onBackClick = { viewModel.selectTab(AppTab.ACTIONS) },
                                        onHumanAgentClick = viewModel::openTicketDetailsHandoff,
                                        onFeedbackClick = viewModel::submitFeedback,
                                        onDismissTip = viewModel::dismissPredictiveTip,
                                        onQuickReplyClick = { reply ->
                                            viewModel.sendQuery(reply, navigateToAssistant = true)
                                        },
                                        onAttachClick = launchPhotoPicker,
                                        onVoiceClick = viewModel::toggleVoiceListening,
                                        onSendClick = { query ->
                                            viewModel.sendQuery(query, navigateToAssistant = true)
                                        },
                                        onActionMessage = viewModel::showToast,
                                    )

                                    AppTab.TICKETS -> TicketsHistoryScreen(
                                        tickets = uiState.tickets,
                                        selectedFilter = uiState.selectedTicketFilter,
                                        onFilterSelected = viewModel::selectTicketFilter,
                                        onTicketClick = viewModel::openTicket,
                                    )

                                    AppTab.GUIDES -> KnowledgeGuidesScreen(
                                        guides = uiState.guides,
                                        expandedGuideId = uiState.expandedGuideId,
                                        onToggleGuide = viewModel::toggleGuideExpanded,
                                        onResolveWithAi = { guide ->
                                            if (guide.id == "guide-billing") {
                                                viewModel.openTicketDetailsHandoff()
                                            } else {
                                                viewModel.sendQuery(guide.aiPrompt, navigateToAssistant = true)
                                            }
                                        },
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
