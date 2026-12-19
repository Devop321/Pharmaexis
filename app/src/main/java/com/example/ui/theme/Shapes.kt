package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

/**
 * ChatBubble Shapes Specification (by @chef)
 *
 * Rules:
 * - 20px (20.dp) large radius for all chat bubbles and standard cards
 * - Asymmetrical bubble corners for conversational flow:
 *     - Sent (User) Bubble: rounded top-start, top-end, bottom-start, with small bottom-end tail
 *     - Received (AI) Bubble: rounded top-start, top-end, bottom-end, with small bottom-start tail
 * - Pill radius for interactive chips, action pills, and status tags
 * - No heavy shadows: crisp borders and clean 1dp elevations
 */

val ChatBubbleRadius = 20.dp
val ChatBubblePillRadius = 999.dp

// Asymmetrical speech bubble shapes
val ChatBubbleSentShape = RoundedCornerShape(
    topStart = 20.dp,
    topEnd = 20.dp,
    bottomStart = 20.dp,
    bottomEnd = 4.dp
)

val ChatBubbleReceivedShape = RoundedCornerShape(
    topStart = 20.dp,
    topEnd = 20.dp,
    bottomEnd = 20.dp,
    bottomStart = 4.dp
)

// Universal 20dp Card and Container Shape
val ChatBubbleCardShape = RoundedCornerShape(20.dp)

// Pill Shape for search bars, buttons, tags
val ChatBubblePillShape = RoundedCornerShape(percent = 50)

val ChatBubbleShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(24.dp)
)
