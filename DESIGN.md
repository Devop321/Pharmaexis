# ChatBubble Design System
> Source: https://designmd.ai/chef/chatbubble  
> Author: @chef  
> License: MIT  

## Overview
ChatBubble is a conversational, real-time, and expressive design system for messaging apps and chat platforms. It prioritizes rapid reading, personality expression, and fluid interaction with generously rounded shapes that feel friendly and approachable.

## Core Palette
- **Primary** (`#22C55E`): Green — sent messages, online status, primary call-to-actions, active indicators.
- **Secondary** (`#3B82F6`): Blue — links, received messages accent, diagnostic tags, information pills.
- **Tertiary** (`#A855F7`): Purple — reactions, premium features, PRO badges.
- **Background** (`#FFFFFF` in Light, `#0F172A` in Dark): Chat canvas background.
- **Surface** (`#F3F4F6` in Light, `#1E293B` in Dark): Received message bubbles and secondary card surfaces.
- **Surface Variant** (`#E5E7EB` in Light, `#334155` in Dark): Subtle bubble borders and inactive chips.
- **Success** (`#22C55E`): Validated state / safe dose.
- **Warning** (`#F59E0B`): Caution / side effect indicators.
- **Error** (`#EF4444`): High alert / contraindications.
- **Info** (`#3B82F6`): Clinical notes and instructions.

## Typography
- **Display / Headers**: Bold, approachable modern sans (General Sans / Roboto / System Sans with tight tracking).
- **Body**: Highly readable humanist sans (DM Sans / Inter) with comfortable line height (`20.sp` to `24.sp`) for quick scanning.
- **Monospace**: For numerical dosages, calculations, code, and timestamps.

## Shapes & Radii
- **Chat Bubble & Card Radius**: `20.dp` large radius (`RoundedCornerShape(20.dp)`) for all primary message bubbles, cards, and dialogue containers.
- **Asymmetric Message Corners**:
  - Sent / User Bubble: `RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp, bottomStart = 20.dp, bottomEnd = 4.dp)`
  - Received / AI Bubble: `RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp, bottomEnd = 20.dp, bottomStart = 4.dp)`
- **Pill Badges & Buttons**: Full pill radius `RoundedCornerShape(percent = 50)` or `RoundedCornerShape(20.dp)` for filter chips, tags, and action triggers.

## Elevation & Depth
- **Rule**: Do NOT apply large heavy shadows to message bubbles. Prefer flat surfaces with subtle 1dp border outlines (`#E5E7EB` or `#334155`) or ultra-soft 1dp–2dp elevation to preserve speed and modern chat aesthetics.

## Touch Targets
- All interactive controls, chips, and bubble triggers meet or exceed the mobile 44px–48dp minimum interactive component size.
