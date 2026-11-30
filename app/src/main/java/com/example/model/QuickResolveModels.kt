package com.example.model

enum class AppTab(val route: String) {
    ASSISTANT("assistant"),
    ACTIONS("actions"),
    TICKETS("tickets"),
    GUIDES("guides"),
}

sealed interface ChatMessageContent {
    data class PlainText(
        val text: String,
        val isPlaceholderSample: Boolean = false,
    ) : ChatMessageContent

    data class OrderTrackingResolution(
        val orderId: String,
        val statusBadge: String,
        val headline: String,
        val carrier: String,
        val trackingId: String,
        val destination: String,
        val currentStep: Int, // 0..3
        val etaLabel: String,
        val resolutionLatencySeconds: String,
    ) : ChatMessageContent

    data class StructuredActionResolution(
        val badgeText: String,
        val headline: String,
        val summary: String,
        val details: List<Pair<String, String>>,
        val primaryActionLabel: String,
        val secondaryActionLabel: String,
        val resolutionLatencySeconds: String,
        val isPlaceholderSample: Boolean = true,
    ) : ChatMessageContent
}

data class ChatMessage(
    val id: String,
    val isFromUser: Boolean,
    val timestamp: String,
    val content: ChatMessageContent,
    val attachmentLabel: String? = null,
    val feedbackGiven: Boolean? = null, // null = none, true = helpful, false = not helpful
)

data class PlanOption(
    val id: String,
    val name: String,
    val badgeText: String,
    val isBadgeEmerald: Boolean,
    val isRecommended: Boolean = false,
    val priceDisplay: String,
    val priceUnit: String,
    val equivalentMonthly: String? = null,
    val description: String,
    val footerIconType: String, // "renew", "bolt", "enterprise"
    val footerLeftText: String,
    val footerActionText: String,
)

enum class TicketStatus(val label: String) {
    ACTIVE("Active"),
    NEEDS_CLARIFICATION("1-Tap Action"),
    RESOLVED("Resolved"),
}

data class SupportTicket(
    val id: String,
    val title: String,
    val subtitle: String,
    val updatedAt: String,
    val status: TicketStatus,
    val priorityLabel: String,
    val opensClarificationScreen: Boolean = false,
)

data class KnowledgeGuide(
    val id: String,
    val category: String,
    val title: String,
    val readTime: String,
    val summary: String,
    val steps: List<String>,
    val aiPrompt: String,
)

enum class HandoffStatus {
    IDLE,
    CONNECTING,
    CONNECTED,
}

data class QuickResolveUiState(
    val activeTab: AppTab = AppTab.ACTIONS,
    val showTicketDetailsHandoff: Boolean = false,
    val messages: List<ChatMessage> = emptyList(),
    val isAiThinking: Boolean = false,
    val isPlaceholderAiMode: Boolean = true,
    val showPredictiveTip: Boolean = true,
    val isVoiceListening: Boolean = false,
    val pendingAttachmentUri: String? = null,
    val selectedPlanId: String = "pro-annual",
    val confirmedPlanMessage: String? = null,
    val handoffStatus: HandoffStatus = HandoffStatus.IDLE,
    val scheduledCallbackSlot: String? = null,
    val tickets: List<SupportTicket> = emptyList(),
    val selectedTicketFilter: String = "All",
    val guides: List<KnowledgeGuide> = emptyList(),
    val expandedGuideId: String? = null,
    val bannerToast: String? = null,
)
