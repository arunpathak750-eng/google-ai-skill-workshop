package com.example.data

import com.example.model.ChatMessageContent
import kotlinx.coroutines.delay

/**
 * Abstraction for AI resolution responses.
 * When Firebase AI Logic is enabled, a FirebaseAiRepository implementation can replace
 * PlaceholderAiRepository without changing ViewModel or UI code.
 */
interface AiRepository {
    val isPlaceholderMode: Boolean
    suspend fun resolveQuery(query: String, hasAttachment: Boolean = false): ChatMessageContent
}

class PlaceholderAiRepository : AiRepository {
    override val isPlaceholderMode: Boolean = true

    override suspend fun resolveQuery(
        query: String,
        hasAttachment: Boolean,
    ): ChatMessageContent {
        delay(550L)
        val normalized = query.lowercase()

        return when {
            normalized.contains("order") || normalized.contains("track") || normalized.contains("4821") -> {
                ChatMessageContent.OrderTrackingResolution(
                    orderId = "#4821",
                    statusBadge = "Confirmed Delivery",
                    headline = "Arriving tomorrow by 6 PM",
                    carrier = "FedEx Express Ground",
                    trackingId = "FX-84920192",
                    destination = "Austin, TX 78701",
                    currentStep = 2,
                    etaLabel = "Tomorrow, Oct 24 • By 6:00 PM",
                    resolutionLatencySeconds = "1.4s",
                )
            }
            normalized.contains("refund") || normalized.contains("return") -> {
                ChatMessageContent.StructuredActionResolution(
                    badgeText = "Sample Auto-Refund Preview",
                    headline = "Eligible for Instant 60s Refund",
                    summary = if (hasAttachment) {
                        "Sample response: Receipt attachment scanned. Order #4821 qualifies for instant store credit or original card refund."
                    } else {
                        "Sample response: Order #4821 qualifies for zero-wait refund processing once returned or cancelled."
                    },
                    details = listOf(
                        "Refund Amount" to "$84.00",
                        "Method" to "Visa •••• 4242",
                        "Processing ETA" to "Under 60 seconds",
                    ),
                    primaryActionLabel = "Confirm Instant Refund",
                    secondaryActionLabel = "Print Return Label",
                    resolutionLatencySeconds = "1.1s",
                    isPlaceholderSample = true,
                )
            }
            normalized.contains("password") || normalized.contains("access") || normalized.contains("2fa") -> {
                ChatMessageContent.StructuredActionResolution(
                    badgeText = "Sample Security Assist",
                    headline = "1-Tap Magic Sign-In Link Ready",
                    summary = "Sample response: Verify your trusted device to bypass 2FA lockout and issue a temporary recovery token.",
                    details = listOf(
                        "Account" to "user@quickresolve.demo",
                        "2FA Method" to "Passkey / SMS Backup",
                        "Link Validity" to "10 minutes",
                    ),
                    primaryActionLabel = "Send Magic Link",
                    secondaryActionLabel = "Reset 2FA Device",
                    resolutionLatencySeconds = "0.9s",
                    isPlaceholderSample = true,
                )
            }
            normalized.contains("courier") || normalized.contains("address") || normalized.contains("delivery time") -> {
                ChatMessageContent.StructuredActionResolution(
                    badgeText = "Sample Courier Dispatch",
                    headline = "Delivery Hold & Reroute Available",
                    summary = "Sample response: FedEx Express Ground allows delivery instruction updates up to 2 hours before local van dispatch.",
                    details = listOf(
                        "Tracking ID" to "FX-84920192",
                        "Window Options" to "10 AM – 2 PM / 2 PM – 6 PM",
                        "Drop-off Locker" to "Austin Downtown #14",
                    ),
                    primaryActionLabel = "Hold at Locker",
                    secondaryActionLabel = "Message Driver",
                    resolutionLatencySeconds = "1.2s",
                    isPlaceholderSample = true,
                )
            }
            else -> {
                val attachmentNote = if (hasAttachment) " (with attached photo)" else ""
                ChatMessageContent.PlainText(
                    text = "Sample AI Response$attachmentNote for \"$query\": QuickResolve AI analyzed your request and prepared 1-tap resolution steps. Enable Firebase in AI Studio to connect live Gemini AI answers.",
                    isPlaceholderSample = true,
                )
            }
        }
    }
}
