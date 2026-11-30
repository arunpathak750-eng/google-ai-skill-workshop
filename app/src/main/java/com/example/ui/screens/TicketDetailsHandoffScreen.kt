package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Apartment
import androidx.compose.material.icons.filled.AttachFile
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DoneAll
import androidx.compose.material.icons.filled.EventRepeat
import androidx.compose.material.icons.filled.HeadsetMic
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import com.example.R
import com.example.model.HandoffStatus
import com.example.model.PlanOption
import com.example.ui.components.BotSparkAvatar
import com.example.ui.components.PulsingStatusDot
import com.example.ui.components.QuickResolveTopHeader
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
import com.example.ui.theme.SlateBackground
import com.example.ui.theme.SlateBorderSubtle
import com.example.ui.theme.SlateMuted
import com.example.ui.theme.SlateOnSurface
import com.example.ui.theme.SlateOnSurfaceVariant
import com.example.ui.theme.SlateOutline
import com.example.ui.theme.SlateSurfaceLow
import com.example.ui.theme.SurfaceWhite

@Composable
fun TicketDetailsHandoffScreen(
    planOptions: List<PlanOption>,
    selectedPlanId: String,
    confirmedPlanMessage: String?,
    handoffStatus: HandoffStatus,
    scheduledCallbackSlot: String?,
    isVoiceListening: Boolean,
    onBackClick: () -> Unit,
    onSelectPlan: (String) -> Unit,
    onConfirmPlan: (PlanOption) -> Unit,
    onTriggerHandoff: () -> Unit,
    onScheduleCallback: (String) -> Unit,
    onVoiceClick: () -> Unit,
    onSendCustomQuery: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    BackHandler(onBack = onBackClick)

    var customInput by rememberSaveable { mutableStateOf("") }
    var showCallbackDialog by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(SlateBackground),
    ) {
        QuickResolveTopHeader(
            title = stringResource(R.string.ticket_details_title),
            subtitle = null,
            showBackButton = true,
            onBackClick = onBackClick,
        )

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentAlignment = Alignment.TopCenter,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 600.dp)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                // Live Operational Status & Human Agent Top Bar Extension
                Surface(
                    color = SlateSurfaceLow,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            PulsingStatusDot(color = EmeraldLive, dotSize = 9.dp, ringSize = 16.dp)
                            Column {
                                Text(
                                    text = "AI Resolution Active",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = SlateOnSurface,
                                )
                                Text(
                                    text = "Response time < 2.4s",
                                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                                    color = SlateOnSurfaceVariant,
                                )
                            }
                        }

                        Surface(
                            onClick = onTriggerHandoff,
                            color = SurfaceWhite,
                            shape = CircleShape,
                            shadowElevation = 1.dp,
                            border = BorderStroke(1.dp, SlateBorderSubtle),
                            modifier = Modifier
                                .height(40.dp)
                                .testTag("handoff_top_agent_button"),
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(5.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.SupportAgent,
                                    contentDescription = null,
                                    tint = OceanBluePrimary,
                                    modifier = Modifier.size(16.dp),
                                )
                                Text(
                                    text = stringResource(R.string.human_agent),
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                                    color = OceanBluePrimary,
                                )
                            }
                        }
                    }
                }

                // Previous Conversation Snippet (User Message)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 2.dp),
                    horizontalArrangement = Arrangement.End,
                ) {
                    Surface(
                        color = OceanBluePrimary,
                        shape = RoundedCornerShape(
                            topStart = 16.dp,
                            topEnd = 4.dp,
                            bottomStart = 16.dp,
                            bottomEnd = 16.dp,
                        ),
                        shadowElevation = 1.dp,
                        modifier = Modifier.widthIn(max = 290.dp),
                    ) {
                        Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)) {
                            Text(
                                text = "I want to upgrade my subscription.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.White,
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Row(
                                modifier = Modifier.align(Alignment.End),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                Text(
                                    text = "9:41 AM",
                                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                                    color = Color.White.copy(alpha = 0.85f),
                                )
                                Icon(
                                    imageVector = Icons.Filled.DoneAll,
                                    contentDescription = null,
                                    tint = Color.White.copy(alpha = 0.85f),
                                    modifier = Modifier.size(13.dp),
                                )
                            }
                        }
                    }
                }

                // AI Clarification Prompt
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    BotSparkAvatar(
                        size = 36.dp,
                        cornerRadius = 18.dp,
                        modifier = Modifier.padding(top = 2.dp),
                    )
                    Surface(
                        color = SurfaceWhite,
                        shape = RoundedCornerShape(
                            topStart = 4.dp,
                            topEnd = 16.dp,
                            bottomStart = 16.dp,
                            bottomEnd = 16.dp,
                        ),
                        border = BorderStroke(1.dp, SlateBorderSubtle.copy(alpha = 0.7f)),
                        shadowElevation = 1.dp,
                        modifier = Modifier.weight(1f),
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = "QuickResolve Bot",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                                    color = OceanBluePrimary,
                                )
                                Surface(
                                    color = SkyFixedContainer,
                                    shape = CircleShape,
                                ) {
                                    Text(
                                        text = "Auto-Clarify",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = OceanBlueDark,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                    )
                                }
                            }
                            Text(
                                text = "Just to be sure, which plan do you want to manage?",
                                style = MaterialTheme.typography.titleMedium,
                                color = SlateOnSurface,
                            )
                            Text(
                                text = "Select an option below to apply instant pricing & discounts without typing.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = SlateOnSurfaceVariant,
                            )
                        }
                    }
                }

                // Instant Plan Confirmation Banner (when user taps action button)
                AnimatedVisibility(visible = confirmedPlanMessage != null) {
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
                            Icon(
                                imageVector = Icons.Filled.CheckCircle,
                                contentDescription = null,
                                tint = EmeraldPrimary,
                                modifier = Modifier.size(20.dp),
                            )
                            Text(
                                text = confirmedPlanMessage.orEmpty(),
                                style = MaterialTheme.typography.labelMedium,
                                color = EmeraldDark,
                            )
                        }
                    }
                }

                // 3 Stacked Interactive Option Cards (Zero-Typing Disambiguation)
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.padding(top = 4.dp),
                ) {
                    planOptions.forEach { plan ->
                        PlanClarificationCard(
                            plan = plan,
                            isSelected = selectedPlanId == plan.id,
                            onSelect = { onSelectPlan(plan.id) },
                            onActionClick = { onConfirmPlan(plan) },
                        )
                    }
                }

                // Smart Fallback Banner (Human Specialist Pre-Attached)
                Surface(
                    color = SurfaceWhite,
                    shape = RoundedCornerShape(18.dp),
                    border = BorderStroke(1.dp, SlateBorderSubtle.copy(alpha = 0.8f)),
                    shadowElevation = 3.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp),
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Row(
                            verticalAlignment = Alignment.Top,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Box(modifier = Modifier.size(48.dp)) {
                                Box(
                                    modifier = Modifier
                                        .size(48.dp)
                                        .clip(CircleShape)
                                        .background(SkyFixedContainer),
                                    contentAlignment = Alignment.Center,
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.SupportAgent,
                                        contentDescription = null,
                                        tint = OceanBlueDark,
                                        modifier = Modifier.size(24.dp),
                                    )
                                }
                                Box(
                                    modifier = Modifier
                                        .align(Alignment.BottomEnd)
                                        .size(14.dp)
                                        .clip(CircleShape)
                                        .background(SurfaceWhite)
                                        .padding(2.dp)
                                        .clip(CircleShape)
                                        .background(EmeraldLive),
                                )
                            }

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Still stuck? Seamless Human Handoff",
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = SlateOnSurface,
                                )
                                Spacer(modifier = Modifier.height(3.dp))
                                Text(
                                    text = buildAnnotatedString {
                                        append("Our specialist receives your chat transcript, account ID, and selected options pre-attached so you ")
                                        withStyle(SpanStyle(fontWeight = FontWeight.SemiBold, color = SlateOnSurface)) {
                                            append("never repeat yourself")
                                        }
                                        append(".")
                                    },
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = SlateOnSurfaceVariant,
                                )
                            }
                        }

                        // Context Preview Pill
                        Surface(
                            color = SkyFixedContainer,
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, SkyBorder.copy(alpha = 0.5f)),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    modifier = Modifier.weight(1f),
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.AttachFile,
                                        contentDescription = null,
                                        tint = OceanBluePrimary,
                                        modifier = Modifier.size(16.dp),
                                    )
                                    Text(
                                        text = "Attached: Subscription Context + Diagnostics (#7291)",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = OceanBlueDark,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                }
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "Pre-loaded",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                                    color = OceanBluePrimary,
                                )
                            }
                        }

                        // High-Contrast Primary CTA in Ocean Blue -> Emerald Connected
                        val ctaColor by animateColorAsState(
                            targetValue = if (handoffStatus == HandoffStatus.CONNECTED) EmeraldPrimary else OceanBluePrimary,
                            label = "handoffCtaColor",
                        )
                        Button(
                            onClick = onTriggerHandoff,
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = ctaColor,
                                contentColor = Color.White,
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp)
                                .testTag("handoff_primary_cta"),
                        ) {
                            when (handoffStatus) {
                                HandoffStatus.IDLE -> {
                                    Icon(
                                        imageVector = Icons.Filled.HeadsetMic,
                                        contentDescription = null,
                                        modifier = Modifier.size(20.dp),
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = "Talk to Specialist (~1 min wait)",
                                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                    )
                                }
                                HandoffStatus.CONNECTING -> {
                                    CircularProgressIndicator(
                                        modifier = Modifier.size(18.dp),
                                        strokeWidth = 2.dp,
                                        color = Color.White,
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = "Connecting specialist with summary...",
                                        style = MaterialTheme.typography.labelLarge,
                                    )
                                }
                                HandoffStatus.CONNECTED -> {
                                    Icon(
                                        imageVector = Icons.Filled.CheckCircle,
                                        contentDescription = null,
                                        modifier = Modifier.size(20.dp),
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = "Agent Elena Connected (Audio ready)",
                                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                    )
                                }
                            }
                        }

                        // Alternate callback action
                        Box(
                            modifier = Modifier.fillMaxWidth(),
                            contentAlignment = Alignment.Center,
                        ) {
                            TextButton(
                                onClick = { showCallbackDialog = true },
                                modifier = Modifier.testTag("schedule_callback_button"),
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Schedule,
                                    contentDescription = null,
                                    tint = OceanBluePrimary,
                                    modifier = Modifier.size(16.dp),
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (scheduledCallbackSlot != null) {
                                        "Callback set: $scheduledCallbackSlot"
                                    } else {
                                        "Or schedule a callback for later"
                                    },
                                    style = MaterialTheme.typography.labelMedium,
                                    color = OceanBluePrimary,
                                )
                            }
                        }
                    }
                }
            }
        }

        // Sticky Minimal Bottom Chat Bar for Custom Queries
        Surface(
            color = SlateBackground.copy(alpha = 0.96f),
            shadowElevation = 6.dp,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                contentAlignment = Alignment.Center,
            ) {
                Surface(
                    color = SurfaceWhite,
                    shape = CircleShape,
                    border = BorderStroke(1.dp, SlateBorderSubtle),
                    shadowElevation = 3.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 600.dp),
                ) {
                    Row(
                        modifier = Modifier.padding(6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        IconButton(
                            onClick = onVoiceClick,
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(if (isVoiceListening) ErrorSoftBg else Color.Transparent)
                                .testTag("handoff_mic_button"),
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Mic,
                                contentDescription = "Voice input",
                                tint = if (isVoiceListening) ErrorSoftText else SlateOutline,
                                modifier = Modifier.size(20.dp),
                            )
                        }

                        BasicTextField(
                            value = customInput,
                            onValueChange = { customInput = it },
                            singleLine = true,
                            textStyle = MaterialTheme.typography.bodyMedium.copy(color = SlateOnSurface),
                            cursorBrush = SolidColor(OceanBluePrimary),
                            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                            keyboardActions = KeyboardActions(
                                onSend = {
                                    if (customInput.isNotBlank()) {
                                        onSendCustomQuery(customInput)
                                        customInput = ""
                                    }
                                },
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .padding(horizontal = 6.dp)
                                .testTag("handoff_query_input"),
                            decorationBox = { innerTextField ->
                                if (customInput.isEmpty()) {
                                    Text(
                                        text = stringResource(R.string.handoff_input_placeholder),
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
                                .background(OceanBluePrimary)
                                .clickable {
                                    if (customInput.isNotBlank()) {
                                        onSendCustomQuery(customInput)
                                        customInput = ""
                                    }
                                }
                                .testTag("handoff_send_button"),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.Send,
                                contentDescription = "Send message",
                                tint = Color.White,
                                modifier = Modifier.size(18.dp),
                            )
                        }
                    }
                }
            }
        }
    }

    if (showCallbackDialog) {
        val slots = listOf("Today, 2:00 PM", "Today, 4:30 PM", "Tomorrow, 10:00 AM")
        AlertDialog(
            onDismissRequest = { showCallbackDialog = false },
            title = { Text("Schedule Specialist Callback", style = MaterialTheme.typography.titleLarge) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Your diagnostics (#7291) and selected plan remain pre-attached.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = SlateOnSurfaceVariant,
                    )
                    slots.forEach { slot ->
                        Surface(
                            onClick = {
                                onScheduleCallback(slot)
                                showCallbackDialog = false
                            },
                            color = SkyFixedContainer,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Schedule,
                                    contentDescription = null,
                                    tint = OceanBlueDark,
                                    modifier = Modifier.size(18.dp),
                                )
                                Text(
                                    text = slot,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = OceanBlueDark,
                                )
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showCallbackDialog = false }) {
                    Text("Close")
                }
            },
        )
    }
}

@Composable
private fun PlanClarificationCard(
    plan: PlanOption,
    isSelected: Boolean,
    onSelect: () -> Unit,
    onActionClick: () -> Unit,
) {
    Box(modifier = Modifier.fillMaxWidth()) {
        Surface(
            onClick = onSelect,
            color = SurfaceWhite,
            shape = RoundedCornerShape(18.dp),
            shadowElevation = if (isSelected) 3.dp else 1.dp,
            border = if (isSelected) {
                BorderStroke(2.dp, OceanBluePrimary)
            } else {
                BorderStroke(1.dp, SlateBorderSubtle.copy(alpha = 0.7f))
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = if (plan.isRecommended) 8.dp else 0.dp)
                .testTag("plan_card_${plan.id}"),
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top,
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Text(
                                text = plan.name,
                                style = MaterialTheme.typography.titleLarge,
                                color = SlateOnSurface,
                            )
                            Surface(
                                color = when {
                                    plan.isBadgeEmerald -> EmeraldSoftBg
                                    plan.isRecommended -> SkyFixedContainer
                                    else -> SlateSurfaceLow
                                },
                                shape = CircleShape,
                                border = if (plan.isBadgeEmerald) BorderStroke(1.dp, EmeraldSoftBorder) else null,
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                                ) {
                                    if (plan.isBadgeEmerald) {
                                        Box(
                                            modifier = Modifier
                                                .size(6.dp)
                                                .clip(CircleShape)
                                                .background(EmeraldLive),
                                        )
                                    }
                                    Text(
                                        text = plan.badgeText,
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                                        color = when {
                                            plan.isBadgeEmerald -> EmeraldDark
                                            plan.isRecommended -> OceanBlueDark
                                            else -> SlateOnSurfaceVariant
                                        },
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        Row(
                            verticalAlignment = Alignment.Bottom,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Text(
                                text = buildAnnotatedString {
                                    withStyle(
                                        SpanStyle(
                                            fontSize = if (plan.priceUnit.isNotEmpty()) 22.sp else 18.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (plan.isRecommended) OceanBluePrimary else SlateOnSurface,
                                        ),
                                    ) {
                                        append(plan.priceDisplay)
                                    }
                                    if (plan.priceUnit.isNotEmpty()) {
                                        withStyle(
                                            SpanStyle(
                                                fontSize = 14.sp,
                                                fontWeight = FontWeight.Normal,
                                                color = SlateOnSurfaceVariant,
                                            ),
                                        ) {
                                            append(plan.priceUnit)
                                        }
                                    }
                                },
                            )
                            if (plan.equivalentMonthly != null) {
                                Surface(
                                    color = SlateSurfaceLow,
                                    shape = RoundedCornerShape(6.dp),
                                ) {
                                    Text(
                                        text = plan.equivalentMonthly,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = SlateOnSurfaceVariant,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = plan.description,
                            style = MaterialTheme.typography.bodyMedium,
                            color = SlateOnSurfaceVariant,
                        )
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    // Selection Radio Indicator
                    Box(
                        modifier = Modifier
                            .size(26.dp)
                            .clip(CircleShape)
                            .background(if (isSelected) OceanBluePrimary else SlateSurfaceLow)
                            .border(
                                width = 1.dp,
                                color = if (isSelected) OceanBluePrimary else SlateBorderSubtle,
                                shape = CircleShape,
                            ),
                        contentAlignment = Alignment.Center,
                    ) {
                        if (isSelected) {
                            Icon(
                                imageVector = Icons.Filled.Check,
                                contentDescription = "Selected",
                                tint = Color.White,
                                modifier = Modifier.size(16.dp),
                            )
                        }
                    }
                }

                // Card Footer Action Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp),
                    ) {
                        Icon(
                            imageVector = when (plan.footerIconType) {
                                "bolt" -> Icons.Filled.Bolt
                                "enterprise" -> Icons.Filled.Apartment
                                else -> Icons.Filled.EventRepeat
                            },
                            contentDescription = null,
                            tint = if (plan.footerIconType == "bolt") EmeraldPrimary else SlateOnSurfaceVariant,
                            modifier = Modifier.size(15.dp),
                        )
                        Text(
                            text = plan.footerLeftText,
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = if (plan.footerIconType == "bolt") FontWeight.SemiBold else FontWeight.Medium,
                            ),
                            color = if (plan.footerIconType == "bolt") EmeraldPrimary else SlateOnSurfaceVariant,
                        )
                    }

                    if (plan.isRecommended) {
                        Button(
                            onClick = onActionClick,
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = OceanBluePrimary,
                                contentColor = Color.White,
                            ),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                            modifier = Modifier
                                .height(36.dp)
                                .testTag("plan_action_${plan.id}"),
                        ) {
                            Text(
                                text = plan.footerActionText,
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = null,
                                modifier = Modifier.size(14.dp),
                            )
                        }
                    } else {
                        Row(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .clickable(onClick = onActionClick)
                                .padding(horizontal = 6.dp, vertical = 4.dp)
                                .testTag("plan_action_${plan.id}"),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text = plan.footerActionText,
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                                color = OceanBluePrimary,
                            )
                            Spacer(modifier = Modifier.width(3.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = null,
                                tint = OceanBluePrimary,
                                modifier = Modifier.size(14.dp),
                            )
                        }
                    }
                }
            }
        }

        // Floating "Recommended" Pill Badge
        if (plan.isRecommended) {
            Surface(
                color = OceanBluePrimary,
                shape = CircleShape,
                shadowElevation = 2.dp,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = (-14).dp, y = 0.dp)
                    .zIndex(2f),
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Icon(
                        imageVector = Icons.Filled.Stars,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(12.dp),
                    )
                    Text(
                        text = "Recommended",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                        color = Color.White,
                    )
                }
            }
        }
    }
}
