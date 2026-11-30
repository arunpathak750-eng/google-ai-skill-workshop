package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AiRepository
import com.example.data.PlaceholderAiRepository
import com.example.model.AppTab
import com.example.model.ChatMessage
import com.example.model.ChatMessageContent
import com.example.model.HandoffStatus
import com.example.model.KnowledgeGuide
import com.example.model.PlanOption
import com.example.model.QuickResolveUiState
import com.example.model.SupportTicket
import com.example.model.TicketStatus
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

class QuickResolveViewModel(
    private val aiRepository: AiRepository = PlaceholderAiRepository(),
) : ViewModel() {

    val planOptions: List<PlanOption> = listOf(
        PlanOption(
            id = "pro-monthly",
            name = "Pro Monthly",
            badgeText = "Current Active Plan",
            isBadgeEmerald = true,
            isRecommended = false,
            priceDisplay = "$19",
            priceUnit = "/mo",
            equivalentMonthly = null,
            description = "Unlimited fast queries, priority AI routing, 5 seats included.",
            footerIconType = "renew",
            footerLeftText = "Renews on Nov 14, 2025",
            footerActionText = "Keep Plan",
        ),
        PlanOption(
            id = "pro-annual",
            name = "Pro Annual",
            badgeText = "Save 25% • 2 Months Free",
            isBadgeEmerald = false,
            isRecommended = true,
            priceDisplay = "$171",
            priceUnit = "/yr",
            equivalentMonthly = "equiv. $14.25/mo",
            description = "Billed annually. All Pro perks + dedicated SLA guarantee & 15 team seats.",
            footerIconType = "bolt",
            footerLeftText = "Instant 1-Tap Upgrade",
            footerActionText = "Upgrade Now",
        ),
        PlanOption(
            id = "enterprise",
            name = "Enterprise Custom",
            badgeText = "Tailored Solution",
            isBadgeEmerald = false,
            isRecommended = false,
            priceDisplay = "Custom Pricing & Invoicing",
            priceUnit = "",
            equivalentMonthly = null,
            description = "Dedicated account manager, customized API volume limits, SOC2 report, 99.99% uptime SLA.",
            footerIconType = "enterprise",
            footerLeftText = "Security & Master MSA",
            footerActionText = "Inquire Quotes",
        ),
    )

    private val _uiState = MutableStateFlow(createInitialState())
    val uiState: StateFlow<QuickResolveUiState> = _uiState.asStateFlow()

    private fun createInitialState(): QuickResolveUiState {
        val initialMessages = listOf(
            ChatMessage(
                id = "msg-user-1",
                isFromUser = true,
                timestamp = "9:41 AM",
                content = ChatMessageContent.PlainText("Where is my order #4821?"),
            ),
            ChatMessage(
                id = "msg-ai-1",
                isFromUser = false,
                timestamp = "9:41 AM",
                content = ChatMessageContent.OrderTrackingResolution(
                    orderId = "#4821",
                    statusBadge = "Confirmed Delivery",
                    headline = "Arriving tomorrow by 6 PM",
                    carrier = "FedEx Express Ground",
                    trackingId = "FX-84920192",
                    destination = "Austin, TX 78701",
                    currentStep = 2,
                    etaLabel = "Tomorrow, Oct 24 • By 6:00 PM",
                    resolutionLatencySeconds = "1.4s",
                ),
                feedbackGiven = null,
            ),
        )

        val initialTickets = listOf(
            SupportTicket(
                id = "#4821",
                title = "Order #4821 — In Transit",
                subtitle = "FedEx Express Ground • Arriving tomorrow by 6:00 PM",
                updatedAt = "Active now",
                status = TicketStatus.ACTIVE,
                priorityLabel = "Priority #1",
                opensClarificationScreen = false,
            ),
            SupportTicket(
                id = "#7291",
                title = "Subscription Plan Upgrade",
                subtitle = "1-tap plan clarification & specialist diagnostics pre-loaded",
                updatedAt = "Today, 9:41 AM",
                status = TicketStatus.NEEDS_CLARIFICATION,
                priorityLabel = "1-Tap Ready",
                opensClarificationScreen = true,
            ),
            SupportTicket(
                id = "#3904",
                title = "Instant Refund — Order #3904",
                subtitle = "$49.50 refunded to Visa •••• 4242 automatically",
                updatedAt = "Yesterday",
                status = TicketStatus.RESOLVED,
                priorityLabel = "42s resolution",
            ),
            SupportTicket(
                id = "#3612",
                title = "Account Access & 2FA Recovery",
                subtitle = "Passkey verification completed without agent wait",
                updatedAt = "Oct 20",
                status = TicketStatus.RESOLVED,
                priorityLabel = "18s resolution",
            ),
        )

        val initialGuides = listOf(
            KnowledgeGuide(
                id = "guide-tracking",
                category = "Orders & Delivery",
                title = "Live Order Tracking & Address Rerouting",
                readTime = "1 min read",
                summary = "Update delivery windows, hold packages at lockers, or check live hub scans instantly.",
                steps = listOf(
                    "Open Actions and tap Track Order or Resume on your active shipment.",
                    "Expand dispatch details to view carrier and tracking ID.",
                    "Tap Change Address before local van dispatch to switch to a pickup locker.",
                ),
                aiPrompt = "Track my order #4821 and show delivery options",
            ),
            KnowledgeGuide(
                id = "guide-refund",
                category = "Returns & Refunds",
                title = "60-Second Instant Refund Eligibility",
                readTime = "1 min read",
                summary = "Most eligible returns trigger automatic refunds as soon as the carrier scans your label.",
                steps = listOf(
                    "Tap Instant Refund on the Fast-Launch Home screen.",
                    "Attach your receipt or item photo using the paperclip button if needed.",
                    "Confirm refund to original card or instant store credit.",
                ),
                aiPrompt = "I want to request an instant refund for my recent order",
            ),
            KnowledgeGuide(
                id = "guide-billing",
                category = "Billing & Plans",
                title = "Switching Between Pro Monthly & Annual",
                readTime = "2 min read",
                summary = "Save 25% with Pro Annual or request custom Enterprise invoicing with zero downtime.",
                steps = listOf(
                    "Select your desired plan directly via 1-Tap Clarification cards.",
                    "Prorated credits apply automatically to your next invoice.",
                    "Need custom MSA/SOC2? Escalate to a specialist with diagnostics pre-attached.",
                ),
                aiPrompt = "I want to upgrade my subscription.",
            ),
            KnowledgeGuide(
                id = "guide-access",
                category = "Security",
                title = "Lost Password & 2FA Device Recovery",
                readTime = "1 min read",
                summary = "Recover locked accounts in under 30 seconds using trusted device magic links.",
                steps = listOf(
                    "Tap Account Access from Quick Actions or Lost password topic.",
                    "Confirm your recovery email or trusted passkey device.",
                    "Use the 10-minute one-tap sign-in link to reset credentials.",
                ),
                aiPrompt = "Help me reset my lost password and 2FA access",
            ),
        )

        return QuickResolveUiState(
            activeTab = AppTab.ACTIONS,
            showTicketDetailsHandoff = false,
            messages = initialMessages,
            isPlaceholderAiMode = aiRepository.isPlaceholderMode,
            tickets = initialTickets,
            guides = initialGuides,
        )
    }

    fun selectTab(tab: AppTab) {
        _uiState.update { it.copy(activeTab = tab, showTicketDetailsHandoff = false) }
    }

    fun openTicketDetailsHandoff() {
        _uiState.update { it.copy(showTicketDetailsHandoff = true) }
    }

    fun closeTicketDetailsHandoff() {
        _uiState.update { it.copy(showTicketDetailsHandoff = false) }
    }

    fun openOrderResolutionInChat() {
        _uiState.update {
            it.copy(
                activeTab = AppTab.ASSISTANT,
                showTicketDetailsHandoff = false,
            )
        }
    }

    fun sendQuery(rawQuery: String, navigateToAssistant: Boolean = true) {
        val query = rawQuery.trim()
        if (query.isEmpty() && _uiState.value.pendingAttachmentUri == null) return

        // Route subscription upgrade intent directly to the 1-Tap Clarification screen if requested from Home/Chat
        val lower = query.lowercase()
        if (lower == "upgrade subscription" || lower == "cancel subscription" || lower == "manage subscription") {
            _uiState.update {
                it.copy(
                    showTicketDetailsHandoff = true,
                    isVoiceListening = false,
                )
            }
            return
        }

        val currentAttachment = _uiState.value.pendingAttachmentUri
        val finalText = if (query.isNotEmpty()) query else "Attached photo for review"
        val userMessage = ChatMessage(
            id = "user-${UUID.randomUUID()}",
            isFromUser = true,
            timestamp = currentTimeLabel(),
            content = ChatMessageContent.PlainText(finalText),
            attachmentLabel = if (currentAttachment != null) "Photo attached" else null,
        )

        _uiState.update {
            it.copy(
                activeTab = if (navigateToAssistant) AppTab.ASSISTANT else it.activeTab,
                showTicketDetailsHandoff = false,
                messages = it.messages + userMessage,
                isAiThinking = true,
                pendingAttachmentUri = null,
                isVoiceListening = false,
            )
        }

        viewModelScope.launch {
            val responseContent = aiRepository.resolveQuery(
                query = finalText,
                hasAttachment = currentAttachment != null,
            )
            val aiMessage = ChatMessage(
                id = "ai-${UUID.randomUUID()}",
                isFromUser = false,
                timestamp = currentTimeLabel(),
                content = responseContent,
            )
            _uiState.update {
                it.copy(
                    messages = it.messages + aiMessage,
                    isAiThinking = false,
                )
            }
        }
    }

    fun submitFeedback(messageId: String, isHelpful: Boolean) {
        _uiState.update { state ->
            state.copy(
                messages = state.messages.map { msg ->
                    if (msg.id == messageId) msg.copy(feedbackGiven = isHelpful) else msg
                },
            )
        }
    }

    fun dismissPredictiveTip() {
        _uiState.update { it.copy(showPredictiveTip = false) }
    }

    fun toggleVoiceListening() {
        _uiState.update { state ->
            val next = !state.isVoiceListening
            state.copy(
                isVoiceListening = next,
                bannerToast = if (next) "Voice listening active — tap mic again or send a quick topic" else null,
            )
        }
    }

    fun setPendingAttachment(uriString: String?) {
        _uiState.update {
            it.copy(
                pendingAttachmentUri = uriString,
                bannerToast = if (uriString != null) "Photo attached and ready to send" else null,
            )
        }
    }

    fun selectPlan(planId: String) {
        _uiState.update {
            it.copy(
                selectedPlanId = planId,
                confirmedPlanMessage = null,
            )
        }
    }

    fun confirmPlanAction(plan: PlanOption) {
        val message = when (plan.id) {
            "pro-annual" -> "Pro Annual ($171/yr) applied! 25% discount active on your account."
            "pro-monthly" -> "Pro Monthly ($19/mo) retained. Next renewal on Nov 14, 2025."
            else -> "Enterprise quote request (#7291) queued for your dedicated account specialist."
        }
        _uiState.update {
            it.copy(
                selectedPlanId = plan.id,
                confirmedPlanMessage = message,
            )
        }
    }

    fun triggerHumanHandoff() {
        if (_uiState.value.handoffStatus != HandoffStatus.IDLE) return
        _uiState.update { it.copy(handoffStatus = HandoffStatus.CONNECTING) }
        viewModelScope.launch {
            delay(1200L)
            _uiState.update { it.copy(handoffStatus = HandoffStatus.CONNECTED) }
        }
    }

    fun scheduleCallback(slot: String) {
        _uiState.update {
            it.copy(
                scheduledCallbackSlot = slot,
                bannerToast = "Callback scheduled for $slot with diagnostics #7291 attached.",
            )
        }
    }

    fun selectTicketFilter(filter: String) {
        _uiState.update { it.copy(selectedTicketFilter = filter) }
    }

    fun openTicket(ticket: SupportTicket) {
        if (ticket.opensClarificationScreen) {
            openTicketDetailsHandoff()
        } else {
            openOrderResolutionInChat()
        }
    }

    fun toggleGuideExpanded(guideId: String) {
        _uiState.update { state ->
            state.copy(
                expandedGuideId = if (state.expandedGuideId == guideId) null else guideId,
            )
        }
    }

    fun showToast(message: String) {
        _uiState.update { it.copy(bannerToast = message) }
    }

    fun clearToast() {
        _uiState.update { it.copy(bannerToast = null) }
    }

    private fun currentTimeLabel(): String =
        SimpleDateFormat("h:mm a", Locale.getDefault()).format(Date())
}
