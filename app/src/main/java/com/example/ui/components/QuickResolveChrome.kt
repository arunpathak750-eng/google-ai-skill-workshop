package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.outlined.Forum
import androidx.compose.material.icons.outlined.History
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.model.AppTab
import com.example.ui.theme.EmeraldLive
import com.example.ui.theme.OceanBluePrimary
import com.example.ui.theme.SlateBackground
import com.example.ui.theme.SlateBorderSubtle
import com.example.ui.theme.SlateOnSurface
import com.example.ui.theme.SlateOnSurfaceVariant
import com.example.ui.theme.SlateOutline
import com.example.ui.theme.SurfaceWhite

const val QUICK_RESOLVE_LOGO_URL =
    "https://lh3.googleusercontent.com/aida/ALJJyrCkuYovpkAab5tC5MaSKt54nvuKHx6ylkJ5RVyw6h_bgTpIYUZ6yeIkT5bm2Gjh17dKvonUAKazksLBlNzMAZJ8wyeu2LlW1kczrkyB7SEB3YIE7UnfkwG69zJzhVSyeyn01q_DKKuvFuDYXdgd7pQdDaiFWvfe8RGwsvGXczwCQDptGtxe8QaHIcoqU2EAwMajp0tLarEbhk8PnUwhda5DfOtgLO0EOiq7MKbjYTI"

@Composable
fun QuickResolveLogoImage(
    modifier: Modifier = Modifier,
    size: Dp = 32.dp,
) {
    AsyncImage(
        model = QUICK_RESOLVE_LOGO_URL,
        contentDescription = stringResource(R.string.app_name),
        placeholder = painterResource(R.drawable.quickresolve_app_icon_1796030177387),
        error = painterResource(R.drawable.quickresolve_app_icon_1796030177387),
        contentScale = ContentScale.Crop,
        modifier = modifier
            .size(size)
            .clip(RoundedCornerShape(8.dp)),
    )
}

@Composable
fun QuickResolveTopHeader(
    title: String,
    subtitle: String?,
    showBackButton: Boolean = false,
    onBackClick: () -> Unit = {},
    onAvatarClick: () -> Unit = {},
) {
    Surface(
        color = SlateBackground.copy(alpha = 0.94f),
        shadowElevation = 2.dp,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(modifier = Modifier.statusBarsPadding()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f),
                ) {
                    if (showBackButton) {
                        IconButton(
                            onClick = onBackClick,
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("header_back_button"),
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Go back",
                                tint = SlateOnSurface,
                            )
                        }
                        Spacer(modifier = Modifier.width(4.dp))
                    }
                    QuickResolveLogoImage(size = 32.dp)
                    Spacer(modifier = Modifier.width(10.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = title,
                            style = MaterialTheme.typography.titleMedium,
                            color = SlateOnSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        if (!subtitle.isNullOrBlank()) {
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

                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .clickable(onClick = onAvatarClick)
                        .testTag("user_avatar_button"),
                    contentAlignment = Alignment.Center,
                ) {
                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .clip(CircleShape)
                            .background(OceanBluePrimary),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Person,
                            contentDescription = "User profile",
                            tint = Color.White,
                            modifier = Modifier.size(18.dp),
                        )
                    }
                }
            }
            HorizontalDivider(color = SlateBorderSubtle.copy(alpha = 0.6f), thickness = 0.5.dp)
        }
    }
}

@Composable
fun QuickResolveBottomNav(
    activeTab: AppTab,
    onTabSelected: (AppTab) -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        color = SlateBackground.copy(alpha = 0.96f),
        shadowElevation = 8.dp,
        modifier = modifier.fillMaxWidth(),
    ) {
        Column {
            HorizontalDivider(color = SlateBorderSubtle.copy(alpha = 0.7f), thickness = 0.75.dp)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .height(68.dp)
                    .padding(horizontal = 8.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                BottomNavItem(
                    tab = AppTab.ASSISTANT,
                    label = stringResource(R.string.nav_assistant),
                    selectedIcon = Icons.Filled.Forum,
                    unselectedIcon = Icons.Outlined.Forum,
                    selected = activeTab == AppTab.ASSISTANT,
                    onClick = { onTabSelected(AppTab.ASSISTANT) },
                )
                BottomNavItem(
                    tab = AppTab.ACTIONS,
                    label = stringResource(R.string.nav_actions),
                    selectedIcon = Icons.Filled.Bolt,
                    unselectedIcon = Icons.Filled.Bolt,
                    selected = activeTab == AppTab.ACTIONS,
                    onClick = { onTabSelected(AppTab.ACTIONS) },
                )
                BottomNavItem(
                    tab = AppTab.TICKETS,
                    label = stringResource(R.string.nav_tickets),
                    selectedIcon = Icons.Filled.History,
                    unselectedIcon = Icons.Outlined.History,
                    selected = activeTab == AppTab.TICKETS,
                    onClick = { onTabSelected(AppTab.TICKETS) },
                )
                BottomNavItem(
                    tab = AppTab.GUIDES,
                    label = stringResource(R.string.nav_guides),
                    selectedIcon = Icons.AutoMirrored.Filled.MenuBook,
                    unselectedIcon = Icons.AutoMirrored.Outlined.MenuBook,
                    selected = activeTab == AppTab.GUIDES,
                    onClick = { onTabSelected(AppTab.GUIDES) },
                )
            }
        }
    }
}

@Composable
private fun BottomNavItem(
    tab: AppTab,
    label: String,
    selectedIcon: ImageVector,
    unselectedIcon: ImageVector,
    selected: Boolean,
    onClick: () -> Unit,
) {
    val containerColor by animateColorAsState(
        targetValue = if (selected) OceanBluePrimary else Color.Transparent,
        animationSpec = tween(200),
        label = "navBg",
    )
    val contentColor by animateColorAsState(
        targetValue = if (selected) Color.White else SlateOutline,
        animationSpec = tween(200),
        label = "navFg",
    )

    Column(
        modifier = Modifier
            .width(74.dp)
            .height(52.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(containerColor)
            .clickable(onClick = onClick)
            .testTag("nav_tab_${tab.route}"),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Icon(
            imageVector = if (selected) selectedIcon else unselectedIcon,
            contentDescription = label,
            tint = contentColor,
            modifier = Modifier.size(22.dp),
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
            ),
            color = contentColor,
            maxLines = 1,
        )
    }
}

@Composable
fun QuickResolveNavRail(
    activeTab: AppTab,
    onTabSelected: (AppTab) -> Unit,
) {
    NavigationRail(
        containerColor = SurfaceWhite,
        modifier = Modifier.statusBarsPadding(),
    ) {
        Spacer(modifier = Modifier.height(12.dp))
        listOf(
            Triple(AppTab.ASSISTANT, R.string.nav_assistant, Icons.Filled.Forum),
            Triple(AppTab.ACTIONS, R.string.nav_actions, Icons.Filled.Bolt),
            Triple(AppTab.TICKETS, R.string.nav_tickets, Icons.Filled.History),
            Triple(AppTab.GUIDES, R.string.nav_guides, Icons.AutoMirrored.Filled.MenuBook),
        ).forEach { (tab, labelRes, icon) ->
            val label = stringResource(labelRes)
            NavigationRailItem(
                selected = activeTab == tab,
                onClick = { onTabSelected(tab) },
                icon = { Icon(icon, contentDescription = label) },
                label = { Text(label) },
                colors = NavigationRailItemDefaults.colors(
                    selectedIconColor = Color.White,
                    selectedTextColor = OceanBluePrimary,
                    indicatorColor = OceanBluePrimary,
                    unselectedIconColor = SlateOutline,
                    unselectedTextColor = SlateOutline,
                ),
            )
        }
    }
}

@Composable
fun BotSparkAvatar(
    modifier: Modifier = Modifier,
    size: Dp = 36.dp,
    cornerRadius: Dp = 14.dp,
) {
    Box(
        modifier = modifier
            .size(size)
            .clip(RoundedCornerShape(cornerRadius))
            .background(OceanBluePrimary),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector = Icons.Filled.Bolt,
            contentDescription = "QuickResolve Bot",
            tint = Color.White,
            modifier = Modifier.size(size * 0.56f),
        )
    }
}

@Composable
fun PulsingStatusDot(
    color: Color = EmeraldLive,
    dotSize: Dp = 8.dp,
    ringSize: Dp = 16.dp,
) {
    val transition = rememberInfiniteTransition(label = "pulse")
    val scale by transition.animateFloat(
        initialValue = 0.8f,
        targetValue = 1.65f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "pulseScale",
    )
    val alpha by transition.animateFloat(
        initialValue = 0.65f,
        targetValue = 0f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "pulseAlpha",
    )

    Box(
        modifier = Modifier.size(ringSize),
        contentAlignment = Alignment.Center,
    ) {
        Box(
            modifier = Modifier
                .size(dotSize)
                .scale(scale)
                .alpha(alpha)
                .clip(CircleShape)
                .background(color),
        )
        Box(
            modifier = Modifier
                .size(dotSize)
                .clip(CircleShape)
                .background(color),
        )
    }
}

@Composable
fun PlaceholderAiNoticeBanner(
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xFFF0F9FF))
            .border(1.dp, Color(0xFFBAE6FD), RoundedCornerShape(12.dp))
            .padding(horizontal = 12.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Icon(
            imageVector = Icons.Filled.Bolt,
            contentDescription = null,
            tint = OceanBluePrimary,
            modifier = Modifier.size(16.dp),
        )
        Text(
            text = stringResource(R.string.placeholder_ai_notice),
            style = MaterialTheme.typography.labelSmall,
            color = Color(0xFF0369A1),
        )
    }
}
