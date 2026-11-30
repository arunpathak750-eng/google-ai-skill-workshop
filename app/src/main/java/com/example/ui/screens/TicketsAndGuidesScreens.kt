package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.TouchApp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.model.KnowledgeGuide
import com.example.model.SupportTicket
import com.example.model.TicketStatus
import com.example.ui.theme.EmeraldDark
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.EmeraldSoftBg
import com.example.ui.theme.EmeraldSoftBorder
import com.example.ui.theme.OceanBlueDark
import com.example.ui.theme.OceanBluePrimary
import com.example.ui.theme.SkyFixedContainer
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
fun TicketsHistoryScreen(
    tickets: List<SupportTicket>,
    selectedFilter: String,
    onFilterSelected: (String) -> Unit,
    onTicketClick: (SupportTicket) -> Unit,
    modifier: Modifier = Modifier,
) {
    val filters = listOf("All", "Active", "Resolved")
    val filteredTickets = when (selectedFilter) {
        "Active" -> tickets.filter { it.status != TicketStatus.RESOLVED }
        "Resolved" -> tickets.filter { it.status == TicketStatus.RESOLVED }
        else -> tickets
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(SlateBackground),
        contentAlignment = Alignment.TopCenter,
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 600.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "Your Resolution History",
                        style = MaterialTheme.typography.headlineMedium,
                        color = SlateOnSurface,
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        filters.forEach { filter ->
                            val selected = selectedFilter == filter
                            FilterChip(
                                selected = selected,
                                onClick = { onFilterSelected(filter) },
                                label = {
                                    Text(
                                        text = filter,
                                        style = MaterialTheme.typography.labelMedium,
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = OceanBluePrimary,
                                    selectedLabelColor = Color.White,
                                    containerColor = SurfaceWhite,
                                    labelColor = SlateOnSurfaceVariant,
                                ),
                                border = FilterChipDefaults.filterChipBorder(
                                    enabled = true,
                                    selected = selected,
                                    borderColor = SlateBorderSubtle,
                                ),
                                modifier = Modifier.testTag("ticket_filter_${filter.lowercase()}"),
                            )
                        }
                    }
                }
            }

            items(filteredTickets, key = { it.id }) { ticket ->
                TicketCard(
                    ticket = ticket,
                    onClick = { onTicketClick(ticket) },
                )
            }
        }
    }
}

@Composable
private fun TicketCard(
    ticket: SupportTicket,
    onClick: () -> Unit,
) {
    Surface(
        onClick = onClick,
        color = SurfaceWhite,
        shape = RoundedCornerShape(18.dp),
        shadowElevation = 2.dp,
        border = BorderStroke(1.dp, SlateBorderSubtle.copy(alpha = 0.75f)),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("ticket_card_${ticket.id}"),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Surface(
                    color = when (ticket.status) {
                        TicketStatus.ACTIVE -> SkyFixedContainer
                        TicketStatus.NEEDS_CLARIFICATION -> SkyFixedContainer
                        TicketStatus.RESOLVED -> EmeraldSoftBg
                    },
                    shape = CircleShape,
                    border = if (ticket.status == TicketStatus.RESOLVED) BorderStroke(1.dp, EmeraldSoftBorder) else null,
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp),
                    ) {
                        Icon(
                            imageVector = when (ticket.status) {
                                TicketStatus.ACTIVE -> Icons.Filled.LocalShipping
                                TicketStatus.NEEDS_CLARIFICATION -> Icons.Filled.TouchApp
                                TicketStatus.RESOLVED -> Icons.Filled.CheckCircle
                            },
                            contentDescription = null,
                            tint = if (ticket.status == TicketStatus.RESOLVED) EmeraldPrimary else OceanBluePrimary,
                            modifier = Modifier.size(14.dp),
                        )
                        Text(
                            text = "${ticket.id} • ${ticket.status.label}",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                            color = if (ticket.status == TicketStatus.RESOLVED) EmeraldDark else OceanBlueDark,
                        )
                    }
                }

                Text(
                    text = ticket.updatedAt,
                    style = MaterialTheme.typography.labelSmall,
                    color = SlateOutline,
                )
            }

            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(
                    text = ticket.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = SlateOnSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = ticket.subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = SlateOnSurfaceVariant,
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = ticket.priorityLabel,
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                    color = OceanBluePrimary,
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = if (ticket.opensClarificationScreen) "1-Tap Clarify" else "Open Chat",
                        style = MaterialTheme.typography.labelMedium,
                        color = OceanBlueDark,
                    )
                    Icon(
                        imageVector = Icons.Filled.ChevronRight,
                        contentDescription = null,
                        tint = OceanBlueDark,
                        modifier = Modifier.size(18.dp),
                    )
                }
            }
        }
    }
}

@Composable
fun KnowledgeGuidesScreen(
    guides: List<KnowledgeGuide>,
    expandedGuideId: String?,
    onToggleGuide: (String) -> Unit,
    onResolveWithAi: (KnowledgeGuide) -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(SlateBackground),
        contentAlignment = Alignment.TopCenter,
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 600.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "Instant Resolution Guides",
                        style = MaterialTheme.typography.headlineMedium,
                        color = SlateOnSurface,
                    )
                    Text(
                        text = "Zero-wait step-by-step playbooks or tap to resolve automatically.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = SlateOnSurfaceVariant,
                    )
                }
            }

            items(guides, key = { it.id }) { guide ->
                val isExpanded = expandedGuideId == guide.id
                Surface(
                    onClick = { onToggleGuide(guide.id) },
                    color = SurfaceWhite,
                    shape = RoundedCornerShape(18.dp),
                    shadowElevation = 2.dp,
                    border = BorderStroke(1.dp, SlateBorderSubtle.copy(alpha = 0.75f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("guide_card_${guide.id}"),
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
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
                                Box(
                                    modifier = Modifier
                                        .size(34.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(SkyFixedContainer),
                                    contentAlignment = Alignment.Center,
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.MenuBook,
                                        contentDescription = null,
                                        tint = OceanBluePrimary,
                                        modifier = Modifier.size(18.dp),
                                    )
                                }
                                Column {
                                    Text(
                                        text = guide.category,
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                                        color = OceanBluePrimary,
                                    )
                                    Text(
                                        text = guide.readTime,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = SlateMuted,
                                    )
                                }
                            }
                            Icon(
                                imageVector = if (isExpanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                                contentDescription = if (isExpanded) "Collapse" else "Expand",
                                tint = SlateOutline,
                            )
                        }

                        Text(
                            text = guide.title,
                            style = MaterialTheme.typography.titleMedium,
                            color = SlateOnSurface,
                        )
                        Text(
                            text = guide.summary,
                            style = MaterialTheme.typography.bodyMedium,
                            color = SlateOnSurfaceVariant,
                        )

                        AnimatedVisibility(visible = isExpanded) {
                            Column(
                                verticalArrangement = Arrangement.spacedBy(10.dp),
                                modifier = Modifier.padding(top = 4.dp),
                            ) {
                                HorizontalDivider(color = SlateSurfaceHigh)
                                Surface(
                                    color = SlateSurfaceLow,
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.fillMaxWidth(),
                                ) {
                                    Column(
                                        modifier = Modifier.padding(12.dp),
                                        verticalArrangement = Arrangement.spacedBy(8.dp),
                                    ) {
                                        guide.steps.forEachIndexed { index, step ->
                                            Row(
                                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                                verticalAlignment = Alignment.Top,
                                            ) {
                                                Box(
                                                    modifier = Modifier
                                                        .size(20.dp)
                                                        .clip(CircleShape)
                                                        .background(OceanBluePrimary),
                                                    contentAlignment = Alignment.Center,
                                                ) {
                                                    Text(
                                                        text = "${index + 1}",
                                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                                        color = Color.White,
                                                    )
                                                }
                                                Text(
                                                    text = step,
                                                    style = MaterialTheme.typography.bodyMedium,
                                                    color = SlateOnSurface,
                                                    modifier = Modifier.weight(1f),
                                                )
                                            }
                                        }
                                    }
                                }

                                Button(
                                    onClick = { onResolveWithAi(guide) },
                                    shape = RoundedCornerShape(12.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = OceanBluePrimary),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(48.dp)
                                        .testTag("guide_resolve_btn_${guide.id}"),
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Bolt,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp),
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = "Resolve this now with AI",
                                        style = MaterialTheme.typography.labelLarge,
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp),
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
