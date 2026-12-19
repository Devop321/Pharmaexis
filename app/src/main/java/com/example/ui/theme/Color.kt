package com.example.ui.theme

import androidx.compose.ui.graphics.Color

/**
 * MEDICO Clinical Design System Colors
 * Professional, calm, medical-grade color palette:
 * - Deep Clinical Teal (#0D5C54) for primary brand identity
 * - Diagnostic Blue (#0284C7) for clinical accents & links
 * - Gold Amber (#F59E0B) for PRO tier and priority highlights
 * - Clean medical neutrals for maximum legibility and eye comfort
 */

// Primary Brand Colors (Clinical Teal)
val MedicoPrimary = Color(0xFF0D5C54)           // Deep medical teal header & primary actions
val MedicoPrimaryDark = Color(0xFF073833)       // Darker pressed shade
val MedicoPrimaryLight = Color(0xFF147A70)      // Lighter teal variant
val MedicoPrimaryContainer = Color(0xFFE6F4F1)  // Soft clinical teal container
val MedicoOnPrimaryContainer = Color(0xFF042F2C)

// Secondary Diagnostic Blue
val MedicoSecondary = Color(0xFF0284C7)         // Diagnostic blue
val MedicoSecondaryContainer = Color(0xFFE0F2FE)// Soft blue container
val MedicoOnSecondaryContainer = Color(0xFF0369A1)

// PRO Tier & Priority Amber Gold
val MedicoProGold = Color(0xFFF59E0B)           // Warm amber gold for PRO badge
val MedicoProGoldDark = Color(0xFFD97706)       // Darker amber
val MedicoProGoldContainer = Color(0xFFFEF3C7)  // Soft gold container
val MedicoOnProGoldContainer = Color(0xFF78350F)

// Clinical Status & Functional Colors
val MedicoSuccess = Color(0xFF16A34A)           // Clinical green for safe/verified
val MedicoSuccessSoft = Color(0xFFDCFCE7)
val MedicoWarning = Color(0xFFF59E0B)           // Caution/dosage warning
val MedicoWarningSoft = Color(0xFFFEF3C7)
val MedicoError = Color(0xFFDC2626)             // Clinical contraindication / alert red
val MedicoErrorSoft = Color(0xFFFEE2E2)

// Light Theme Canvas
val MedicoBgLight = Color(0xFFF8FAFC)           // Clean medical off-white background
val MedicoSurfaceLight = Color(0xFFFFFFFF)      // Pure white card surface
val MedicoSurfaceVariantLight = Color(0xFFF1F5F9) // Filter chips & muted containers
val MedicoTextPrimaryLight = Color(0xFF0F172A)    // High contrast slate body
val MedicoTextSecondaryLight = Color(0xFF475569)  // Clinical metadata, generic names
val MedicoOutlineLight = Color(0xFFE2E8F0)        // Delicate borders

// Dark Theme Canvas
val MedicoBgDark = Color(0xFF0B131E)            // Deep midnight slate background
val MedicoSurfaceDark = Color(0xFF131F2E)       // Dark card surface
val MedicoSurfaceVariantDark = Color(0xFF1E2D3D)// Dark filter chips
val MedicoTextPrimaryDark = Color(0xFFF8FAFC)
val MedicoTextSecondaryDark = Color(0xFF94A3B8)
val MedicoOutlineDark = Color(0xFF1E293B)
