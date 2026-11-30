package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.AttachFile
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CurrencyExchange
import androidx.compose.material.icons.filled.DoneAll
import androidx.compose.material.icons.filled.EditLocationAlt
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.filled.NearMe
import androidx.compose.material.icons.filled.Route
import androidx.compose.material.icons.filled.ThumbDown
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material.icons.filled.TipsAndUpdates
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.ChatMessage
import com.example.model.ChatMessageContent
import com.example.ui.components.BotSparkAvatar
import com.example.ui.components.PlaceholderAiNoticeBanner
import com.example.ui.components.PulsingStatusDot
import com.example.ui.theme.EmeraldDark
import com.example.ui.theme.EmeraldLive
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.EmeraldSoftBg
import com.example.ui.theme.EmeraldSoftBorder
import com.example.ui.theme.ErrorSoftBg
import com.example.ui.theme.ErrorSoftText
import com.example.ui.theme.OceanBlueDark
import com.example.ui.theme.OceanBluePrimary
import com.example.ui.theme.SkyBorder
import com.example.ui.theme.SkyFixedContainer
import com.example.ui.theme.SkySoftSurface
import com.example.ui.theme.SlateBackground
import com.example.ui.theme.SlateBorderSubtle
import com.example.ui.theme.SlateMuted
import com.example.ui.theme.SlateOnSurface
import com.example.ui.theme.SlateOnSurfaceVariant
import com.example.ui.theme.SlateOutline
import com.example.ui.theme.SlateSurfaceHigh
import com.example.ui.theme.SlateSurfaceLow
import com.example.ui.theme.SurfaceWhite

@Composable
fun ActiveResolutionChatScreen(
    messages: List<ChatMessage>,
    isAiThinking: Boolean,
    isPlaceholderAiMode: Boolean,
    showPredictiveTip: Boolean,
    isVoiceListening: Boolean,
    hasPendingAttachment: Boolean,
    onBackClick: () -> Unit,
    onHumanAgentClick: () -> Unit,
    onFeedbackClick: (String, Boolean) -> Unit,
    onDismissTip: () -> Unit,
    onQuickReplyClick: (String) -> Unit,
    onAttachClick: () -> Unit,
    onVoiceClick: () -> Unit,
    onSendClick: (String) -> Unit,
    onActionMessage: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    var inputText by rememberSaveable { mutableStateOf("") }
    val listState = rememberLazyListState()

    LaunchedEffect(messages.size, isAiThinking) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.size)
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(SlateBackground),
        contentAlignment = Alignment.TopCenter,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 600.dp),
        ) {
            // Sticky Chat Sub-header (Active • Instant AI + Human Agent Pill)
            Surface(
                color = SlateBackground.copy(alpha = 0.96f),
                shadowElevation = 2.dp,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f),
                    ) {
                        IconButton(
                            onClick = onBackClick,
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("chat_back_button"),
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Go back",
                                tint = SlateOnSurface,
                            )
                        }
                        Column {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                Text(
                                    text = stringResource(R.string.app_name),
                                    style = MaterialTheme.typography.titleMedium,
                                    color = SlateOnSurface,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                                Icon(
                                    imageVector = Icons.Filled.Verified,
                                    contentDescription = "Verified AI",
                                    tint = OceanBluePrimary,
                                    modifier = Modifier.size(16.dp),
                                )
                            }
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                PulsingStatusDot(color = EmeraldLive, dotSize = 7.dp, ringSize = 12.dp)
                                Text(
                                    text = stringResource(R.string.active_instant_ai),
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                                    color = EmeraldPrimary,
                                )
                            }
                        }
                    }

                    Surface(
                        onClick = onHumanAgentClick,
                        color = SkyFixedContainer,
                        shape = CircleShape,
                        shadowElevation = 1.dp,
                        modifier = Modifier
                            .height(40.dp)
                            .padding(end = 4.dp)
                            .testTag("chat_human_agent_button"),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Headphones,
                                contentDescription = null,
                                tint = OceanBlueDark,
                                modifier = Modifier.size(18.dp),
                            )
                            Text(
                                text = stringResource(R.string.human_agent),
                                style = MaterialTheme.typography.labelMedium,
                                color = OceanBlueDark,
                            )
                        }
                    }
                }
            }

            // Chat Resolution Stream
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                item {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        if (isPlaceholderAiMode) {
                            PlaceholderAiNoticeBanner()
                        }
                        Surface(
                            color = SlateSurfaceHigh.copy(alpha = 0.85f),
                            shape = CircleShape,
                        ) {
                            Text(
                                text = "Today, 9:41 AM",
                                style = MaterialTheme.typography.labelSmall,
                                color = SlateOnSurfaceVariant,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                            )
                        }
                    }
                }

                items(messages, key = { it.id }) { message ->
                    if (message.isFromUser) {
                        UserOutgoingBubble(message = message)
                    } else {
                        AiResolutionMessageItem(
                            message = message,
                            onFeedbackClick = { helpful -> onFeedbackClick(message.id, helpful) },
                            onActionTrigger = onActionMessage,
                        )
                    }
                }

                if (isAiThinking) {
                    item {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            BotSparkAvatar(size = 36.dp, cornerRadius = 14.dp)
                            Surface(
                                color = SurfaceWhite,
                                shape = RoundedCornerShape(16.dp),
                                border = BorderStroke(1.dp, SlateBorderSubtle),
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                                ) {
                                    CircularProgressIndicator(
                                        modifier = Modifier.size(16.dp),
                                        strokeWidth = 2.dp,
                                        color = OceanBluePrimary,
                                    )
                                    Text(
                                        text = "Resolving with instant AI...",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = SlateOnSurfaceVariant,
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Sticky Bottom Interaction Deck
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                SlateBackground.copy(alpha = 0f),
                                SlateBackground.copy(alpha = 0.96f),
                                SlateBackground,
                            ),
                        ),
                    )
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                // Predictive Tip Floating Pill
                AnimatedVisibility(
                    visible = showPredictiveTip,
                    enter = fadeIn() + expandVertically(),
                    exit = fadeOut() + shrinkVertically(),
                    modifier = Modifier.align(Alignment.CenterHorizontally),
                ) {
                    Surface(
                        color = SurfaceWhite.copy(alpha = 0.96f),
                        shape = CircleShape,
                        border = BorderStroke(1.dp, SkyFixedContainer),
                        shadowElevation = 2.dp,
                    ) {
                        Row(
                            modifier = Modifier.padding(start = 12.dp, end = 6.dp, top = 5.dp, bottom = 5.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Filled.TipsAndUpdates,
                                contentDescription = null,
                                tint = OceanBluePrimary,
                                modifier = Modifier.size(15.dp),
                            )
                            Text(
                                text = "Tip: Say “Change delivery time” or tap below",
                                style = MaterialTheme.typography.labelSmall,
                                color = SlateOnSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                            Box(
                                modifier = Modifier
                                    .size(24.dp)
                                    .clip(CircleShape)
                                    .clickable(onClick = onDismissTip)
                                    .testTag("dismiss_tip_button"),
                                contentAlignment = Alignment.Center,
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Close,
                                    contentDescription = "Dismiss tip",
                                    tint = SlateMuted,
                                    modifier = Modifier.size(14.dp),
                                )
                            }
                        }
                    }
                }

                // Quick-Replies Horizontal Carousel
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    QuickReplyChip(
                        icon = Icons.Filled.CurrencyExchange,
                        label = "Request refund",
                        onClick = { onQuickReplyClick("Request refund") },
                    )
                    QuickReplyChip(
                        icon = Icons.Filled.Call,
                        label = "Contact courier",
                        onClick = { onQuickReplyClick("Contact courier") },
                    )
                    QuickReplyChip(
                        icon = Icons.Filled.Bolt,
                        label = "Upgrade subscription",
                        onClick = { onQuickReplyClick("Upgrade subscription") },
                    )
                    QuickReplyChip(
                        icon = Icons.Filled.MoreHoriz,
                        label = "Something else",
                        onClick = { inputText = "I need help with something else" },
                    )
                }

                // Pill Input Typing Bar
                Surface(
                    color = SurfaceWhite,
                    shape = CircleShape,
                    shadowElevation = 4.dp,
                    border = BorderStroke(1.dp, SlateBorderSubtle),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier.padding(6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        IconButton(
                            onClick = onAttachClick,
                            modifier = Modifier
                                .size(44.dp)
                                .testTag("chat_attach_button"),
                        ) {
                            Icon(
                                imageVector = Icons.Filled.AttachFile,
                                contentDescription = "Add attachment",
                                tint = if (hasPendingAttachment) OceanBluePrimary else SlateOnSurfaceVariant,
                                modifier = Modifier.size(21.dp),
                            )
                        }

                        BasicTextField(
                            value = inputText,
                            onValueChange = { inputText = it },
                            singleLine = true,
                            textStyle = MaterialTheme.typography.bodyMedium.copy(color = SlateOnSurface),
                            cursorBrush = SolidColor(OceanBluePrimary),
                            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                            keyboardActions = KeyboardActions(
                                onSend = {
                                    if (inputText.isNotBlank() || hasPendingAttachment) {
                                        onSendClick(inputText)
                                        inputText = ""
                                    }
                                },
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .padding(horizontal = 4.dp)
                                .testTag("chat_text_input"),
                            decorationBox = { innerTextField ->
                                if (inputText.isEmpty()) {
                                    Text(
                                        text = if (hasPendingAttachment) {
                                            "Photo attached • Add note or send"
                                        } else {
                                            stringResource(R.string.chat_input_placeholder)
                                        },
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = SlateMuted,
                                    )
                                }
                                innerTextField()
                            },
                        )

                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(if (isVoiceListening) ErrorSoftBg else SkySoftSurface)
                                .clickable(onClick = onVoiceClick)
                                .testTag("chat_mic_button"),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Mic,
                                contentDescription = "Use microphone",
                                tint = if (isVoiceListening) ErrorSoftText else OceanBluePrimary,
                                modifier = Modifier.size(20.dp),
                            )
                        }

                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(OceanBluePrimary)
                                .clickable {
                                    if (inputText.isNotBlank() || hasPendingAttachment) {
                                        onSendClick(inputText)
                                        inputText = ""
                                    }
                                }
                                .testTag("chat_send_button"),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = Icons.Filled.ArrowUpward,
                                contentDescription = "Send query",
                                tint = Color.White,
                                modifier = Modifier.size(20.dp),
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun UserOutgoingBubble(message: ChatMessage) {
    val text = when (val c = message.content) {
        is ChatMessageContent.PlainText -> c.text
        else -> ""
    }
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.End,
    ) {
        Surface(
            color = OceanBluePrimary,
            shape = RoundedCornerShape(
                topStart = 18.dp,
                topEnd = 4.dp,
                bottomStart = 18.dp,
                bottomEnd = 18.dp,
            ),
            shadowElevation = 1.dp,
            modifier = Modifier.widthIn(max = 300.dp),
        ) {
            Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
                if (message.attachmentLabel != null) {
                    Text(
                        text = message.attachmentLabel,
                        style = MaterialTheme.typography.labelSmall,
                        color = SkyFixedContainer,
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                }
                Text(
                    text = text,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White,
                )
            }
        }
        Spacer(modifier = Modifier.height(4.dp))
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            modifier = Modifier.padding(end = 4.dp),
        ) {
            Text(
                text = message.timestamp,
                style = MaterialTheme.typography.labelSmall,
                color = SlateOutline,
            )
            Icon(
                imageVector = Icons.Filled.DoneAll,
                contentDescription = "Read",
                tint = OceanBluePrimary,
                modifier = Modifier.size(15.dp),
            )
        }
    }
}

@Composable
private fun AiResolutionMessageItem(
    message: ChatMessage,
    onFeedbackClick: (Boolean) -> Unit,
    onActionTrigger: (String) -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        BotSparkAvatar(
            size = 36.dp,
            cornerRadius = 14.dp,
            modifier = Modifier.padding(top = 4.dp),
        )

        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            when (val content = message.content) {
                is ChatMessageContent.OrderTrackingResolution -> {
                    OrderTrackingCard(
                        content = content,
                        timestamp = message.timestamp,
                        onTrackLiveClick = { onActionTrigger("Live GPS ping: Truck 4.2 miles away in Austin, TX") },
                        onChangeAddressClick = { onActionTrigger("Change delivery address for order #4821") },
                    )
                }
                is ChatMessageContent.StructuredActionResolution -> {
                    StructuredResolutionCard(
                        content = content,
                        timestamp = message.timestamp,
                        onPrimaryClick = { onActionTrigger("${content.primaryActionLabel} confirmed!") },
                        onSecondaryClick = { onActionTrigger("${content.secondaryActionLabel} initiated") },
                    )
                }
                is ChatMessageContent.PlainText -> {
                    Surface(
                        color = SurfaceWhite,
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, SlateBorderSubtle),
                        shadowElevation = 1.dp,
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            if (content.isPlaceholderSample) {
                                Text(
                                    text = "SAMPLE AI RESPONSE",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = OceanBlueDark,
                                )
                            }
                            Text(
                                text = content.text,
                                style = MaterialTheme.typography.bodyMedium,
                                color = SlateOnSurface,
                            )
                            Text(
                                text = message.timestamp,
                                style = MaterialTheme.typography.labelSmall,
                                color = SlateMuted,
                            )
                        }
                    }
                }
            }

            // Helpfulness Feedback Micro-Interaction Row
            FeedbackRow(
                feedbackGiven = message.feedbackGiven,
                onFeedbackClick = onFeedbackClick,
            )
        }
    }
}

@Composable
private fun OrderTrackingCard(
    content: ChatMessageContent.OrderTrackingResolution,
    timestamp: String,
    onTrackLiveClick: () -> Unit,
    onChangeAddressClick: () -> Unit,
) {
    var detailsExpanded by rememberSaveable { mutableStateOf(false) }

    Surface(
        color = SurfaceWhite,
        shape = RoundedCornerShape(18.dp),
        shadowElevation = 2.dp,
        border = BorderStroke(1.dp, SlateBorderSubtle.copy(alpha = 0.75f)),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            // TL;DR Confirmed Delivery Banner
            Surface(
                color = EmeraldSoftBg,
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, EmeraldSoftBorder),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .clip(CircleShape)
                            .background(EmeraldPrimary),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = Icons.Filled.LocalShipping,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(19.dp),
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = content.statusBadge.uppercase(),
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = EmeraldDark,
                        )
                        Text(
                            text = content.headline,
                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                            color = SlateOnSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
            }

            // Carrier & Quick Details Accordion
            Surface(
                color = SlateSurfaceLow,
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, SlateBorderSubtle.copy(alpha = 0.8f)),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { detailsExpanded = !detailsExpanded }
                            .padding(12.dp)
                            .testTag("dispatch_details_accordion"),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Info,
                                contentDescription = null,
                                tint = OceanBluePrimary,
                                modifier = Modifier.size(18.dp),
                            )
                            Text(
                                text = "View dispatch details",
                                style = MaterialTheme.typography.labelMedium,
                                color = SlateOnSurface,
                            )
                        }
                        Icon(
                            imageVector = if (detailsExpanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                            contentDescription = if (detailsExpanded) "Collapse" else "Expand",
                            tint = SlateMuted,
                        )
                    }

                    AnimatedVisibility(visible = detailsExpanded) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 14.dp, end = 14.dp, bottom = 12.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            HorizontalDivider(color = SlateSurfaceHigh)
                            DispatchRow(label = "Carrier", value = content.carrier)
                            DispatchRow(label = "Tracking ID", value = content.trackingId, isMono = true)
                            DispatchRow(label = "Destination", value = content.destination)
                        }
                    }
                }
            }

            // Interactive Delivery Progress Card
            Surface(
                color = SlateSurfaceLow,
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, SlateBorderSubtle.copy(alpha = 0.8f)),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Route,
                                contentDescription = null,
                                tint = OceanBluePrimary,
                                modifier = Modifier.size(20.dp),
                            )
                            Text(
                                text = "Transit Status",
                                style = MaterialTheme.typography.labelLarge,
                                color = SlateOnSurface,
                            )
                        }
                        Surface(
                            color = SkyFixedContainer,
                            shape = CircleShape,
                        ) {
                            Text(
                                text = "On Schedule",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                                color = OceanBlueDark,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                            )
                        }
                    }

                    // 4-Step Tracker Flow
                    TransitStepTracker(currentStep = content.currentStep)

                    // ETA Badge Box
                    Surface(
                        color = SurfaceWhite,
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, SlateBorderSubtle.copy(alpha = 0.7f)),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Filled.CalendarMonth,
                                contentDescription = null,
                                tint = OceanBluePrimary,
                                modifier = Modifier.size(20.dp),
                            )
                            Column {
                                Text(
                                    text = "Estimated Arrival",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = SlateOutline,
                                )
                                Text(
                                    text = content.etaLabel,
                                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                    color = SlateOnSurface,
                                )
                            }
                        }
                    }

                    // Thumb-friendly Action Buttons
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Button(
                            onClick = onTrackLiveClick,
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = OceanBluePrimary,
                                contentColor = Color.White,
                            ),
                            contentPadding = PaddingValues(horizontal = 10.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("track_live_button"),
                        ) {
                            Icon(
                                imageVector = Icons.Filled.NearMe,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp),
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Track Live",
                                style = MaterialTheme.typography.labelLarge,
                                maxLines = 1,
                            )
                        }

                        Surface(
                            onClick = onChangeAddressClick,
                            color = SkyFixedContainer,
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, SkyBorder),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("change_address_button"),
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center,
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.EditLocationAlt,
                                    contentDescription = null,
                                    tint = OceanBlueDark,
                                    modifier = Modifier.size(18.dp),
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "Change Address",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = OceanBlueDark,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }
                        }
                    }
                }
            }

            // Micro Resolution Badge
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Icon(
                        imageVector = Icons.Filled.Bolt,
                        contentDescription = null,
                        tint = OceanBluePrimary,
                        modifier = Modifier.size(16.dp),
                    )
                    Text(
                        text = "Resolved in ${content.resolutionLatencySeconds} by AI engine",
                        style = MaterialTheme.typography.labelSmall,
                        color = SlateOutline,
                    )
                }
                Text(
                    text = timestamp,
                    style = MaterialTheme.typography.labelSmall,
                    color = SlateMuted,
                )
            }
        }
    }
}

@Composable
private fun StructuredResolutionCard(
    content: ChatMessageContent.StructuredActionResolution,
    timestamp: String,
    onPrimaryClick: () -> Unit,
    onSecondaryClick: () -> Unit,
) {
    Surface(
        color = SurfaceWhite,
        shape = RoundedCornerShape(18.dp),
        shadowElevation = 2.dp,
        border = BorderStroke(1.dp, SlateBorderSubtle.copy(alpha = 0.8f)),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Surface(
                color = SkyFixedContainer,
                shape = CircleShape,
            ) {
                Text(
                    text = content.badgeText,
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = OceanBlueDark,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                )
            }
            Text(
                text = content.headline,
                style = MaterialTheme.typography.titleMedium,
                color = SlateOnSurface,
            )
            Text(
                text = content.summary,
                style = MaterialTheme.typography.bodyMedium,
                color = SlateOnSurfaceVariant,
            )
            Surface(
                color = SlateSurfaceLow,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    content.details.forEach { (k, v) ->
                        DispatchRow(label = k, value = v)
                    }
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Button(
                    onClick = onPrimaryClick,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = OceanBluePrimary),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp),
                ) {
                    Text(
                        text = content.primaryActionLabel,
                        style = MaterialTheme.typography.labelMedium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
                Surface(
                    onClick = onSecondaryClick,
                    color = SkyFixedContainer,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp),
                ) {
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 8.dp)) {
                        Text(
                            text = content.secondaryActionLabel,
                            style = MaterialTheme.typography.labelMedium,
                            color = OceanBlueDark,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(
                    text = "Resolved in ${content.resolutionLatencySeconds}",
                    style = MaterialTheme.typography.labelSmall,
                    color = SlateOutline,
                )
                Text(
                    text = timestamp,
                    style = MaterialTheme.typography.labelSmall,
                    color = SlateMuted,
                )
            }
        }
    }
}

@Composable
private fun DispatchRow(
    label: String,
    value: String,
    isMono: Boolean = false,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = SlateOutline,
        )
        Text(
            text = value,
            style = MaterialTheme.typography.labelMedium.copy(
                fontFamily = if (isMono) FontFamily.Monospace else MaterialTheme.typography.labelMedium.fontFamily,
                fontWeight = FontWeight.SemiBold,
            ),
            color = if (isMono) OceanBluePrimary else SlateOnSurface,
        )
    }
}

@Composable
private fun TransitStepTracker(currentStep: Int) {
    val steps = listOf("Ordered", "Shipped", "Transit", "Delivery")
    Box(modifier = Modifier.fillMaxWidth()) {
        // Connecting line behind circles
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 14.dp),
        ) {
            Box(
                modifier = Modifier
                    .weight(0.66f)
                    .height(2.5.dp)
                    .background(OceanBluePrimary),
            )
            Box(
                modifier = Modifier
                    .weight(0.34f)
                    .height(2.5.dp)
                    .background(SlateSurfaceHigh),
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            steps.forEachIndexed { index, label ->
                val isCompleted = index < currentStep
                val isActive = index == currentStep
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(28.dp)
                            .clip(CircleShape)
                            .background(
                                when {
                                    isCompleted || isActive -> OceanBluePrimary
                                    else -> SlateSurfaceHigh
                                },
                            ),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = when {
                                isCompleted -> Icons.Filled.Check
                                isActive -> Icons.Filled.LocalShipping
                                else -> Icons.Filled.Home
                            },
                            contentDescription = label,
                            tint = if (isCompleted || isActive) Color.White else SlateOutline,
                            modifier = Modifier.size(15.dp),
                        )
                    }
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = if (isActive) FontWeight.Bold else FontWeight.Medium,
                        ),
                        color = when {
                            isActive -> OceanBluePrimary
                            isCompleted -> SlateOutline
                            else -> SlateMuted
                        },
                    )
                }
            }
        }
    }
}

@Composable
private fun FeedbackRow(
    feedbackGiven: Boolean?,
    onFeedbackClick: (Boolean) -> Unit,
) {
    if (feedbackGiven != null) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier.padding(horizontal = 4.dp),
        ) {
            Icon(
                imageVector = Icons.Filled.CheckCircle,
                contentDescription = null,
                tint = EmeraldPrimary,
                modifier = Modifier.size(18.dp),
            )
            Text(
                text = "Thanks for your feedback!",
                style = MaterialTheme.typography.labelMedium,
                color = EmeraldPrimary,
            )
        }
    } else {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = "Was this fast & helpful?",
                style = MaterialTheme.typography.labelMedium,
                color = SlateOnSurfaceVariant,
            )
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(SlateSurfaceHigh)
                        .clickable { onFeedbackClick(true) }
                        .testTag("feedback_thumb_up"),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = Icons.Filled.ThumbUp,
                        contentDescription = "Helpful",
                        tint = SlateOnSurfaceVariant,
                        modifier = Modifier.size(17.dp),
                    )
                }
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(SlateSurfaceHigh)
                        .clickable { onFeedbackClick(false) }
                        .testTag("feedback_thumb_down"),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = Icons.Filled.ThumbDown,
                        contentDescription = "Not helpful",
                        tint = SlateOnSurfaceVariant,
                        modifier = Modifier.size(17.dp),
                    )
                }
            }
        }
    }
}

@Composable
private fun QuickReplyChip(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit,
) {
    Surface(
        onClick = onClick,
        color = SkyFixedContainer,
        shape = CircleShape,
        border = BorderStroke(1.dp, SkyFixedContainer),
        modifier = Modifier
            .height(40.dp)
            .testTag("quick_reply_${label.lowercase().replace(" ", "_")}"),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = OceanBlueDark,
                modifier = Modifier.size(17.dp),
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = OceanBlueDark,
            )
        }
    }
}
