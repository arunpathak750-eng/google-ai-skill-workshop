package com.example.ui.screens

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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.AssignmentReturn
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.AttachFile
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.CurrencyExchange
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Key
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.LockReset
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Radar
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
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
import com.example.ui.theme.SkyFixedContainer
import com.example.ui.theme.SlateBackground
import com.example.ui.theme.SlateBorderSubtle
import com.example.ui.theme.SlateOnSurface
import com.example.ui.theme.SlateOnSurfaceVariant
import com.example.ui.theme.SlateOutline
import com.example.ui.theme.SlateSurfaceHigh
import com.example.ui.theme.SlateSurfaceLow
import com.example.ui.theme.SurfaceWhite

@Composable
fun FastLaunchHomeScreen(
    isVoiceListening: Boolean,
    hasPendingAttachment: Boolean,
    onHistoryClick: () -> Unit,
    onResumeOrderClick: () -> Unit,
    onQuickActionClick: (String) -> Unit,
    onBillingHelpClick: () -> Unit,
    onTopicClick: (String) -> Unit,
    onGuaranteedBannerClick: () -> Unit,
    onAttachClick: () -> Unit,
    onVoiceClick: () -> Unit,
    onSubmitQuery: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    var inputText by rememberSaveable { mutableStateOf("") }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(SlateBackground),
        contentAlignment = Alignment.TopCenter,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 600.dp)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            // Greeting Header Section
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    // Avg. reply < 3 sec pill
                    Surface(
                        color = EmeraldSoftBg,
                        shape = CircleShape,
                        border = BorderStroke(1.dp, EmeraldSoftBorder),
                        shadowElevation = 1.dp,
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            PulsingStatusDot(color = EmeraldLive, dotSize = 7.dp, ringSize = 12.dp)
                            Icon(
                                imageVector = Icons.Filled.Bolt,
                                contentDescription = null,
                                tint = EmeraldDark,
                                modifier = Modifier.size(14.dp),
                            )
                            Text(
                                text = stringResource(R.string.avg_reply_badge),
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                                color = EmeraldDark,
                            )
                        }
                    }

                    // History Pill Button
                    Surface(
                        onClick = onHistoryClick,
                        color = SlateSurfaceHigh,
                        shape = CircleShape,
                        modifier = Modifier.testTag("home_history_button"),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Filled.History,
                                contentDescription = stringResource(R.string.history_label),
                                tint = SlateOnSurfaceVariant,
                                modifier = Modifier.size(16.dp),
                            )
                            Text(
                                text = stringResource(R.string.history_label),
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                                color = SlateOnSurfaceVariant,
                            )
                            Box(
                                modifier = Modifier
                                    .size(6.dp)
                                    .clip(CircleShape)
                                    .background(OceanBluePrimary),
                            )
                        }
                    }
                }

                Column(modifier = Modifier.padding(top = 4.dp)) {
                    Text(
                        text = stringResource(R.string.home_headline),
                        style = MaterialTheme.typography.headlineLarge,
                        color = SlateOnSurface,
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = stringResource(R.string.home_subheadline),
                        style = MaterialTheme.typography.bodyMedium,
                        color = SlateOnSurfaceVariant,
                    )
                }
            }

            // Active Inquiry Card (Order #4821 — In Transit)
            Surface(
                color = SurfaceWhite,
                shape = RoundedCornerShape(18.dp),
                shadowElevation = 2.dp,
                border = BorderStroke(1.dp, SlateBorderSubtle.copy(alpha = 0.7f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("active_inquiry_card"),
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .clip(CircleShape)
                                    .background(EmeraldLive),
                            )
                            Text(
                                text = stringResource(R.string.active_inquiry_label),
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.SemiBold,
                                    letterSpacing = androidx.compose.ui.unit.TextUnit(0.8f, androidx.compose.ui.unit.TextUnitType.Sp),
                                ),
                                color = SlateOutline,
                            )
                        }
                        Text(
                            text = stringResource(R.string.priority_badge),
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                            color = OceanBluePrimary,
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(SkyFixedContainer),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = Icons.Filled.LocalShipping,
                                contentDescription = null,
                                tint = OceanBluePrimary,
                                modifier = Modifier.size(24.dp),
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Order #4821 — In Transit",
                                style = MaterialTheme.typography.titleMedium,
                                color = SlateOnSurface,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                            Text(
                                text = "Estimated delivery tomorrow by 6:00 PM",
                                style = MaterialTheme.typography.bodyMedium,
                                color = SlateOnSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.weight(1f),
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .clip(CircleShape)
                                    .background(EmeraldPrimary),
                            )
                            Text(
                                text = "Cleared Regional Sorting Hub",
                                style = MaterialTheme.typography.labelSmall,
                                color = SlateOnSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }

                        Spacer(modifier = Modifier.width(8.dp))

                        Button(
                            onClick = onResumeOrderClick,
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = OceanBluePrimary,
                                contentColor = Color.White,
                            ),
                            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("resume_order_button"),
                        ) {
                            Text(
                                text = stringResource(R.string.resume_cta),
                                style = MaterialTheme.typography.labelLarge,
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp),
                            )
                        }
                    }
                }
            }

            // Quick Actions 2x2 Grid
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = stringResource(R.string.quick_actions_title),
                        style = MaterialTheme.typography.labelLarge,
                        color = SlateOnSurface,
                    )
                    Text(
                        text = stringResource(R.string.tap_to_trigger),
                        style = MaterialTheme.typography.labelSmall,
                        color = SlateOnSurfaceVariant,
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    QuickActionGridCard(
                        icon = Icons.Filled.Radar,
                        title = "Track Order",
                        subtitle = "Live GPS & ETA",
                        testTag = "quick_action_track_order",
                        onClick = { onQuickActionClick("Where is my order #4821?") },
                        modifier = Modifier.weight(1f),
                    )
                    QuickActionGridCard(
                        icon = Icons.Filled.CurrencyExchange,
                        title = "Instant Refund",
                        subtitle = "Auto-processed 60s",
                        testTag = "quick_action_instant_refund",
                        onClick = { onQuickActionClick("Request instant refund for order #4821") },
                        modifier = Modifier.weight(1f),
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    QuickActionGridCard(
                        icon = Icons.Filled.Key,
                        title = "Account Access",
                        subtitle = "Reset & 2FA bypass",
                        testTag = "quick_action_account_access",
                        onClick = { onQuickActionClick("Help with account access and 2FA reset") },
                        modifier = Modifier.weight(1f),
                    )
                    QuickActionGridCard(
                        icon = Icons.Filled.ReceiptLong,
                        title = "Billing Help",
                        subtitle = "Invoices & plans",
                        testTag = "quick_action_billing_help",
                        onClick = onBillingHelpClick,
                        modifier = Modifier.weight(1f),
                    )
                }
            }

            // Horizontal Common Topics Pills
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = stringResource(R.string.common_topics_title),
                    style = MaterialTheme.typography.labelSmall,
                    color = SlateOnSurfaceVariant,
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    TopicPill(
                        icon = Icons.Filled.LockReset,
                        label = "Lost password",
                        isSkyStyled = true,
                        onClick = { onTopicClick("Lost password reset help") },
                    )
                    TopicPill(
                        icon = Icons.AutoMirrored.Filled.AssignmentReturn,
                        label = "Return item",
                        isSkyStyled = true,
                        onClick = { onTopicClick("Return item from order #4821") },
                    )
                    TopicPill(
                        icon = Icons.Filled.Cancel,
                        label = "Manage subscription",
                        isSkyStyled = true,
                        onClick = onBillingHelpClick,
                    )
                    TopicPill(
                        icon = Icons.Filled.SupportAgent,
                        label = "Agent callback",
                        isSkyStyled = false,
                        onClick = onGuaranteedBannerClick,
                    )
                }
            }

            // Guaranteed Resolution Assurance Banner
            Surface(
                onClick = onGuaranteedBannerClick,
                color = SlateSurfaceLow,
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, SlateBorderSubtle.copy(alpha = 0.7f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("guaranteed_resolution_banner"),
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.weight(1f),
                    ) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(RoundedCornerShape(11.dp))
                                .background(EmeraldSoftBg),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = Icons.Filled.VerifiedUser,
                                contentDescription = null,
                                tint = EmeraldPrimary,
                                modifier = Modifier.size(20.dp),
                            )
                        }
                        Column {
                            Text(
                                text = stringResource(R.string.guaranteed_resolution_title),
                                style = MaterialTheme.typography.labelMedium,
                                color = SlateOnSurface,
                            )
                            Text(
                                text = stringResource(R.string.guaranteed_resolution_subtitle),
                                style = MaterialTheme.typography.labelSmall,
                                color = SlateOnSurfaceVariant,
                            )
                        }
                    }
                    Icon(
                        imageVector = Icons.Filled.ChevronRight,
                        contentDescription = null,
                        tint = SlateOutline,
                        modifier = Modifier.size(20.dp),
                    )
                }
            }

            // Bottom Thumb-Friendly Input Bar Anchor
            Column(
                modifier = Modifier.padding(top = 4.dp, bottom = 12.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Icon(
                        imageVector = Icons.Filled.Bolt,
                        contentDescription = null,
                        tint = OceanBluePrimary,
                        modifier = Modifier.size(14.dp),
                    )
                    Text(
                        text = if (hasPendingAttachment) {
                            "Photo attached • Type question or tap send"
                        } else {
                            stringResource(R.string.voice_or_tap_hint)
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = SlateOnSurfaceVariant,
                    )
                }

                Surface(
                    color = SurfaceWhite,
                    shape = CircleShape,
                    shadowElevation = 4.dp,
                    border = BorderStroke(1.dp, SlateBorderSubtle),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        IconButton(
                            onClick = onAttachClick,
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("home_attach_button"),
                        ) {
                            Icon(
                                imageVector = Icons.Filled.AttachFile,
                                contentDescription = "Attach receipt or photo",
                                tint = if (hasPendingAttachment) OceanBluePrimary else SlateOnSurfaceVariant,
                                modifier = Modifier.size(20.dp),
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
                                        onSubmitQuery(inputText)
                                        inputText = ""
                                    }
                                },
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .padding(horizontal = 4.dp)
                                .testTag("home_query_input"),
                            decorationBox = { innerTextField ->
                                if (inputText.isEmpty()) {
                                    Text(
                                        text = stringResource(R.string.home_input_placeholder),
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = SlateOutline,
                                    )
                                }
                                innerTextField()
                            },
                        )

                        IconButton(
                            onClick = {
                                if (inputText.isNotBlank() || hasPendingAttachment) {
                                    onSubmitQuery(inputText)
                                    inputText = ""
                                }
                            },
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("home_send_button"),
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.Send,
                                contentDescription = "Send query",
                                tint = if (inputText.isNotBlank() || hasPendingAttachment) OceanBluePrimary else SlateOutline,
                                modifier = Modifier.size(20.dp),
                            )
                        }

                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(if (isVoiceListening) ErrorSoftBg else OceanBluePrimary)
                                .clickable(onClick = onVoiceClick)
                                .testTag("home_mic_button"),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Mic,
                                contentDescription = "Voice input",
                                tint = if (isVoiceListening) ErrorSoftText else Color.White,
                                modifier = Modifier.size(22.dp),
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun QuickActionGridCard(
    icon: ImageVector,
    title: String,
    subtitle: String,
    testTag: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        onClick = onClick,
        color = SurfaceWhite,
        shape = RoundedCornerShape(18.dp),
        shadowElevation = 2.dp,
        border = BorderStroke(1.dp, SlateBorderSubtle.copy(alpha = 0.7f)),
        modifier = modifier.testTag(testTag),
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(SkyFixedContainer),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = OceanBluePrimary,
                    modifier = Modifier.size(22.dp),
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = SlateOnSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.labelSmall,
                color = SlateOnSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
private fun TopicPill(
    icon: ImageVector,
    label: String,
    isSkyStyled: Boolean,
    onClick: () -> Unit,
) {
    Surface(
        onClick = onClick,
        color = if (isSkyStyled) SkyFixedContainer else SlateSurfaceHigh,
        shape = CircleShape,
        shadowElevation = 1.dp,
        modifier = Modifier
            .height(44.dp)
            .testTag("topic_pill_${label.lowercase().replace(" ", "_")}"),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (isSkyStyled) OceanBluePrimary else EmeraldPrimary,
                modifier = Modifier.size(16.dp),
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = if (isSkyStyled) OceanBlueDark else SlateOnSurface,
            )
        }
    }
}
