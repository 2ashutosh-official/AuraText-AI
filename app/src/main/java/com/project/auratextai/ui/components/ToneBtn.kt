package com.project.auratextai.ui.components

import com.project.auratextai.data.model.ToneType
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Tone Selection Button
 * Interactive button for selecting a tone with emoji and label
 */
@Composable
fun ToneButton(
    tone: ToneType,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    isSelected: Boolean = false
) {
    val scale by animateFloatAsState(
        targetValue = if (enabled) 1f else 0.95f,
        animationSpec = tween(durationMillis = 200),
        label = "scale"
    )

    val containerColor by animateColorAsState(
        targetValue = when {
            isSelected -> MaterialTheme.colorScheme.primary
            !enabled -> MaterialTheme.colorScheme.surfaceVariant
            else -> MaterialTheme.colorScheme.primaryContainer
        },
        animationSpec = tween(durationMillis = 300),
        label = "containerColor"
    )

    val contentColor by animateColorAsState(
        targetValue = when {
            isSelected -> MaterialTheme.colorScheme.onPrimary
            !enabled -> MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
            else -> MaterialTheme.colorScheme.onPrimaryContainer
        },
        animationSpec = tween(durationMillis = 300),
        label = "contentColor"
    )

    ElevatedButton(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier
            .scale(scale)
            .height(80.dp),
        shape = RoundedCornerShape(19.dp),
        colors = ButtonDefaults.elevatedButtonColors(
            containerColor = containerColor,
            contentColor = contentColor,
            disabledContainerColor = MaterialTheme.colorScheme.surfaceVariant,
            disabledContentColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
        ),
        elevation = ButtonDefaults.elevatedButtonElevation(
            defaultElevation = if (isSelected) 10.dp else 3.dp,
            pressedElevation = 4.dp,
            disabledElevation = 0.dp
        ),
        border = if (isSelected) {
            BorderStroke(2.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.5f))
        } else null,
        contentPadding = PaddingValues(12.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            // Emoji
            Text(
                text = tone.emoji,
                fontSize = 32.sp,
                modifier = Modifier.padding(bottom = 4.dp)
            )

            // Tone name
            Text(
                text = tone.displayName,
                fontSize = 14.sp,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                textAlign = TextAlign.Center,
                lineHeight = 16.sp,
                maxLines = 2
            )
        }
    }
}

/**
 * Compact Tone Button - Smaller version for limited space
 */
@Composable
fun CompactToneButton(
    tone: ToneType,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    OutlinedButton(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier.height(56.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = if (enabled)
                MaterialTheme.colorScheme.surface
            else
                MaterialTheme.colorScheme.surfaceVariant
        ),
        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = tone.emoji,
                fontSize = 20.sp
            )
            Text(
                text = tone.displayName,
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

/**
 * Tone Button with Description - Shows additional info on hover/long press
 */
@Composable
fun ToneButtonWithDescription(
    tone: ToneType,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    showDescription: Boolean = false
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (enabled)
                MaterialTheme.colorScheme.primaryContainer
            else
                MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            // Main button
            ToneButton(
                tone = tone,
                onClick = onClick,
                enabled = enabled,
                modifier = Modifier.fillMaxWidth()
            )

            // Description (expandable)
            if (showDescription) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Makes your text {tone.description}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

/**
 * Tone Button Grid - Displays all tones in a grid layout
 */
@Composable
fun ToneButtonGrid(
    selectedTone: ToneType? = null,
    onToneSelected: (ToneType) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    columns: Int = 2
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Split tones into rows
        ToneType.values().toList().chunked(columns).forEach { rowTones ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                rowTones.forEach { tone ->
                    ToneButton(
                        tone = tone,
                        onClick = { onToneSelected(tone) },
                        enabled = enabled,
                        isSelected = tone == selectedTone,
                        modifier = Modifier.weight(1f)
                    )
                }

                // Add empty space if row is incomplete
                if (rowTones.size < columns) {
                    repeat(columns - rowTones.size) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

/**
 * Horizontal Tone Buttons - Scrollable row for landscape/tablets
 */
@Composable
fun HorizontalToneButtons(
    selectedTone: ToneType? = null,
    onToneSelected: (ToneType) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        ToneType.values().forEach { tone ->
            CompactToneButton(
                tone = tone,
                onClick = { onToneSelected(tone) },
                enabled = enabled,
                modifier = Modifier.width(140.dp)
            )
        }
    }
}

/**
 * Loading Tone Button - Shows loading state during AI processing
 */
@Composable
fun LoadingToneButton(
    tone: ToneType,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.height(90.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)
        )
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                CircularProgressIndicator(
                    modifier = Modifier.size(24.dp),
                    strokeWidth = 3.dp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "${tone.emoji} Processing...",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
            }
        }
    }
}

/**
 * Preview for development
 */
@Composable
fun ToneButtonPreview() {
    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = "Regular Tone Buttons",
                    style = MaterialTheme.typography.titleMedium
                )

                // Grid layout
                ToneButtonGrid(
                    selectedTone = ToneType.PROFESSIONAL,
                    onToneSelected = {},
                    enabled = true
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Compact Buttons",
                    style = MaterialTheme.typography.titleMedium
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    CompactToneButton(
                        tone = ToneType.PROFESSIONAL,
                        onClick = {},
                        modifier = Modifier.weight(1f)
                    )
//                    CompactToneButton(
//                        tone = ToneType.FRIENDLY,
//                        onClick = {},
//                        modifier = Modifier.weight(1f)
//                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Loading State",
                    style = MaterialTheme.typography.titleMedium
                )

                LoadingToneButton(
                    tone = ToneType.POETIC,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}