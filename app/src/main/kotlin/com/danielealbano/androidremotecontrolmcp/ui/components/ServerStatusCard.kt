@file:Suppress("FunctionNaming", "MagicNumber", "UnusedPrivateMember", "LongMethod", "LongParameterList")

package com.danielealbano.androidremotecontrolmcp.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.PowerSettingsNew
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.danielealbano.androidremotecontrolmcp.R
import com.danielealbano.androidremotecontrolmcp.data.model.ChannelConnectionStatus
import com.danielealbano.androidremotecontrolmcp.data.model.ServerStatus
import com.danielealbano.androidremotecontrolmcp.ui.theme.AndroidRemoteControlMcpTheme
import com.danielealbano.androidremotecontrolmcp.ui.theme.StatusGreenLight
import com.danielealbano.androidremotecontrolmcp.ui.theme.WarningAmber

private const val STATUS_DOT_SIZE_DP = 8
private const val ANIMATION_DURATION_MS = 300
private const val BUTTON_PROGRESS_SIZE_DP = 16

@Composable
fun ServerStatusCard(
    serverStatus: ServerStatus,
    channelStatus: ChannelConnectionStatus,
    channelEnabled: Boolean,
    onMcpStartClick: () -> Unit,
    onMcpStopClick: () -> Unit,
    onChannelStartClick: () -> Unit,
    onChannelStopClick: () -> Unit,
    startEnabled: Boolean,
    modifier: Modifier = Modifier,
    mcpStartBlockedMessage: String? = null,
    channelStatusKnown: Boolean = true,
    mcpBusy: Boolean = false,
) {
    val mcpRunning = serverStatus is ServerStatus.Running
    val mcpTransient = serverStatus is ServerStatus.Starting || serverStatus is ServerStatus.Stopping
    val mcpColor = serverStatusToColor(serverStatus, isDarkTheme = false)
    val mcpStatusText = serverStatusToText(serverStatus)
    val mcpStatusShortText = serverStatusToText(serverStatus, shortError = true)
    val mcpButtonEnabled = mcpStartStopButtonEnabled(serverStatus, startEnabled, mcpStartBlockedMessage != null)
    val mcpButtonDescription =
        stringResource(
            if (mcpRunning) R.string.server_service_stop else R.string.server_service_start,
            stringResource(R.string.server_service_mcp),
        )
    val mcpStatusDescription =
        stringResource(R.string.server_service_status, stringResource(R.string.server_service_mcp), mcpStatusText)
    val announceMcpChanges = rememberChangedSinceShown(mcpStatusDescription, ready = true)

    val haloColor by animateColorAsState(
        targetValue =
            when {
                mcpRunning -> StatusGreenLight
                mcpTransient -> WarningAmber
                mcpButtonEnabled -> MaterialTheme.colorScheme.primary
                else -> Color(0xFF9CA3AF)
            },
        animationSpec = tween(durationMillis = ANIMATION_DURATION_MS),
        label = "heroHaloColor",
    )

    Column(
        modifier =
            modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        colors =
                            listOf(
                                haloColor.copy(alpha = 0.08f),
                                MaterialTheme.colorScheme.surfaceContainerLowest,
                            ),
                    ),
                ),
    ) {
        HeroPowerSection(
            haloColor = haloColor,
            mcpColor = mcpColor,
            mcpRunning = mcpRunning,
            mcpTransient = mcpTransient,
            mcpBusy = mcpBusy,
            mcpButtonEnabled = mcpButtonEnabled,
            mcpButtonDescription = mcpButtonDescription,
            mcpStatusDescription = mcpStatusDescription,
            mcpStatusShortText = mcpStatusShortText,
            announceMcpChanges = announceMcpChanges,
            errorMessage = (serverStatus as? ServerStatus.Error)?.message,
            blockedMessage =
                if (mcpStartBlockedVisible(serverStatus, mcpStartBlockedMessage)) {
                    mcpStartBlockedMessage.orEmpty()
                } else {
                    null
                },
            onClick = if (mcpRunning) onMcpStopClick else onMcpStartClick,
        )

        HorizontalDivider(
            color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f),
            thickness = 0.5.dp,
            modifier = Modifier.padding(horizontal = 20.dp),
        )

        // Flat secondary row: Event Channel
        Box(modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)) {
            ServiceRow(
                label = stringResource(R.string.event_channel_name),
                statusText = channelStatusToText(channelStatus, channelEnabled),
                statusColor = channelStatusToColor(channelStatus, channelEnabled, isDarkTheme = false),
                running = channelEnabled,
                statusKnown = channelStatusKnown,
                buttonEnabled = channelStartStopButtonEnabled(channelEnabled, startEnabled),
                onButtonClick = if (channelEnabled) onChannelStopClick else onChannelStartClick,
            )
        }
    }
}

@Composable
private fun HeroPowerSection(
    haloColor: Color,
    mcpColor: Color,
    mcpRunning: Boolean,
    mcpTransient: Boolean,
    mcpBusy: Boolean,
    mcpButtonEnabled: Boolean,
    mcpButtonDescription: String,
    mcpStatusDescription: String,
    mcpStatusShortText: String,
    announceMcpChanges: Boolean,
    errorMessage: String?,
    blockedMessage: String?,
    onClick: () -> Unit,
) {
    Column(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 28.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(
            modifier =
                Modifier
                    .size(132.dp)
                    .clip(CircleShape)
                    .background(haloColor.copy(alpha = 0.12f)),
            contentAlignment = Alignment.Center,
        ) {
            Surface(
                shape = CircleShape,
                color =
                    when {
                        mcpRunning -> StatusGreenLight
                        mcpButtonEnabled -> MaterialTheme.colorScheme.primary
                        else -> Color(0xFFD1D5DB)
                    },
                shadowElevation = if (mcpButtonEnabled || mcpRunning) 6.dp else 0.dp,
                modifier =
                    Modifier
                        .size(96.dp)
                        .clip(CircleShape)
                        .clickable(
                            enabled = mcpButtonEnabled,
                            role = Role.Button,
                            onClick = onClick,
                        ).semantics { contentDescription = mcpButtonDescription },
            ) {
                Box(contentAlignment = Alignment.Center) {
                    if (mcpBusy || mcpTransient) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(34.dp).clearAndSetSemantics {},
                            color = Color.White,
                            strokeWidth = 3.dp,
                        )
                    } else {
                        Icon(
                            imageVector = Icons.Rounded.PowerSettingsNew,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(40.dp),
                        )
                    }
                }
            }
        }

        Spacer(Modifier.height(18.dp))

        Text(
            text = stringResource(if (mcpRunning) R.string.server_action_stop else R.string.server_action_start),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurface,
        )

        Spacer(Modifier.height(8.dp))

        Surface(
            shape = CircleShape,
            color = mcpColor.copy(alpha = 0.12f),
            modifier =
                Modifier.clearAndSetSemantics {
                    contentDescription = mcpStatusDescription
                    if (announceMcpChanges && !mcpTransient) {
                        liveRegion = LiveRegionMode.Polite
                    }
                },
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Canvas(modifier = Modifier.size(STATUS_DOT_SIZE_DP.dp)) {
                    drawCircle(color = mcpColor)
                }
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = mcpStatusShortText,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Medium,
                    color = mcpColor,
                )
            }
        }

        if (errorMessage != null) {
            Spacer(Modifier.height(12.dp))
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.7f),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(
                    text = errorMessage,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onErrorContainer,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                )
            }
        }

        if (blockedMessage != null) {
            Spacer(Modifier.height(8.dp))
            Text(
                text = stringResource(R.string.server_start_blocked, blockedMessage),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error,
            )
        }
    }
}

internal fun mcpStartStopButtonEnabled(
    status: ServerStatus,
    startEnabled: Boolean,
    startBlocked: Boolean = false,
): Boolean =
    when (status) {
        is ServerStatus.Running -> true
        is ServerStatus.Stopped, is ServerStatus.Error -> startEnabled && !startBlocked
        else -> false
    }

internal fun mcpStartBlockedVisible(
    status: ServerStatus,
    message: String?,
): Boolean = message != null && status !is ServerStatus.Running

internal fun channelStartStopButtonEnabled(
    channelEnabled: Boolean,
    startEnabled: Boolean,
): Boolean = if (channelEnabled) true else startEnabled

@Composable
private fun ServiceRow(
    label: String,
    statusText: String,
    statusColor: Color,
    running: Boolean,
    statusKnown: Boolean = true,
    transientStatus: Boolean = false,
    buttonEnabled: Boolean,
    onButtonClick: () -> Unit,
    busy: Boolean = false,
) {
    val buttonDescription =
        stringResource(if (running) R.string.server_service_stop else R.string.server_service_start, label)
    val statusDescription = stringResource(R.string.server_service_status, label, statusText)
    val announceChanges = rememberChangedSinceShown(statusDescription, ready = statusKnown)
    val animatedColor by animateColorAsState(
        targetValue = statusColor,
        animationSpec = tween(durationMillis = ANIMATION_DURATION_MS),
        label = "statusColor",
    )

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f),
        ) {
            Canvas(modifier = Modifier.size(STATUS_DOT_SIZE_DP.dp)) {
                drawCircle(color = animatedColor)
            }
            Spacer(modifier = Modifier.width(8.dp))
            Column(
                modifier =
                    Modifier.clearAndSetSemantics {
                        contentDescription = statusDescription
                        if (announceChanges && !transientStatus) {
                            liveRegion = LiveRegionMode.Polite
                        }
                    },
            ) {
                Text(
                    text = label,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium,
                )
                Text(
                    text = statusText,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }

        FilledTonalButton(
            onClick = onButtonClick,
            enabled = buttonEnabled,
            shape = RoundedCornerShape(10.dp),
        ) {
            if (busy) {
                CircularProgressIndicator(
                    modifier = Modifier.size(BUTTON_PROGRESS_SIZE_DP.dp).clearAndSetSemantics {},
                    color = LocalContentColor.current,
                    strokeWidth = 2.dp,
                )
                Spacer(modifier = Modifier.width(8.dp))
            }
            Text(
                text = stringResource(if (running) R.string.server_action_stop else R.string.server_action_start),
                modifier = Modifier.semantics { contentDescription = buttonDescription },
            )
        }
    }
}

@Composable
private fun serverStatusToText(
    status: ServerStatus,
    shortError: Boolean = false,
): String =
    when (status) {
        is ServerStatus.Running -> {
            stringResource(R.string.server_status_running)
        }

        is ServerStatus.Stopped -> {
            stringResource(R.string.server_status_stopped)
        }

        is ServerStatus.Starting -> {
            stringResource(R.string.server_status_starting)
        }

        is ServerStatus.Stopping -> {
            stringResource(R.string.server_status_stopping)
        }

        is ServerStatus.Error -> {
            if (shortError) {
                stringResource(R.string.server_status_error_short)
            } else {
                stringResource(R.string.server_status_error, status.message)
            }
        }
    }

private fun serverStatusToColor(
    status: ServerStatus,
    @Suppress("UNUSED_PARAMETER") isDarkTheme: Boolean,
): Color =
    when (status) {
        is ServerStatus.Running -> StatusGreenLight
        is ServerStatus.Stopped -> Color(0xFF6B7280)
        is ServerStatus.Starting -> WarningAmber
        is ServerStatus.Stopping -> WarningAmber
        is ServerStatus.Error -> Color(0xFFDC2626)
    }

@Composable
private fun channelStatusToText(
    status: ChannelConnectionStatus,
    enabled: Boolean,
): String =
    if (!enabled) {
        stringResource(R.string.server_status_stopped)
    } else {
        when (status) {
            is ChannelConnectionStatus.Idle -> stringResource(R.string.channel_status_idle)
            is ChannelConnectionStatus.Active -> stringResource(R.string.channel_status_active)
            is ChannelConnectionStatus.Error -> status.message
        }
    }

private fun channelStatusToColor(
    status: ChannelConnectionStatus,
    enabled: Boolean,
    @Suppress("UNUSED_PARAMETER") isDarkTheme: Boolean,
): Color =
    if (!enabled) {
        Color(0xFF9CA3AF)
    } else {
        when (status) {
            is ChannelConnectionStatus.Idle -> Color(0xFF6B7280)
            is ChannelConnectionStatus.Active -> StatusGreenLight
            is ChannelConnectionStatus.Error -> Color(0xFFDC2626)
        }
    }

@Preview(showBackground = true)
@Composable
private fun ServerStatusCardStoppedPreview() {
    AndroidRemoteControlMcpTheme {
        ServerStatusCard(
            serverStatus = ServerStatus.Stopped,
            channelStatus = ChannelConnectionStatus.Idle,
            channelEnabled = false,
            onMcpStartClick = {},
            onMcpStopClick = {},
            onChannelStartClick = {},
            onChannelStopClick = {},
            startEnabled = true,
        )
    }
}
