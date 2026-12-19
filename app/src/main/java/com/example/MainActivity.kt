package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.*
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme(darkTheme = viewModel.isDarkMode) {
                // Silky smooth transition between Main App and Detail Screen
                AnimatedContent(
                    targetState = viewModel.selectedMedicineForDetail,
                    transitionSpec = {
                        if (targetState != null) {
                            (fadeIn(animationSpec = tween(280)) + slideInHorizontally { it / 3 })
                                .togetherWith(fadeOut(animationSpec = tween(200)) + slideOutHorizontally { -it / 4 })
                        } else {
                            (fadeIn(animationSpec = tween(240)) + slideInHorizontally { -it / 4 })
                                .togetherWith(fadeOut(animationSpec = tween(200)) + slideOutHorizontally { it / 3 })
                        }
                    },
                    label = "DetailScreenAnimatedTransition",
                    modifier = Modifier.fillMaxSize()
                ) { selectedMed ->
                    if (selectedMed != null) {
                        DetailScreen(
                            medicine = selectedMed,
                            isHindi = viewModel.isHindi,
                            onBack = { viewModel.selectedMedicineForDetail = null }
                        )
                    } else {
                        Scaffold(
                            topBar = {
                                val showTopBar = viewModel.currentScreen != Screen.Home ||
                                        viewModel.isHeaderChromeVisible ||
                                        viewModel.searchQuery.isNotBlank()

                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(
                                            if (showTopBar) MaterialTheme.colorScheme.primary
                                            else MaterialTheme.colorScheme.background
                                        )
                                ) {
                                    // Keep status bar inset permanently clear of clock/notch even when topBar collapses
                                    Spacer(modifier = Modifier.windowInsetsTopHeight(WindowInsets.statusBars))

                                    AnimatedVisibility(
                                        visible = showTopBar,
                                        enter = expandVertically(animationSpec = tween(220)) + fadeIn(animationSpec = tween(200)),
                                        exit = shrinkVertically(animationSpec = tween(220)) + fadeOut(animationSpec = tween(180))
                                    ) {
                                        Surface(
                                            color = MaterialTheme.colorScheme.primary,
                                            shape = RoundedCornerShape(bottomStart = 20.dp, bottomEnd = 20.dp),
                                            shadowElevation = 2.dp,
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Box(
                                                modifier = Modifier
                                                    .padding(start = 20.dp, end = 20.dp, top = 12.dp, bottom = 16.dp)
                                            ) {
                                                Row(
                                                    modifier = Modifier.fillMaxWidth(),
                                                    horizontalArrangement = Arrangement.SpaceBetween,
                                                    verticalAlignment = Alignment.CenterVertically
                                                ) {
                                                    Column {
                                                        Text(
                                                            text = "Pharmexis",
                                                            fontWeight = FontWeight.Black,
                                                            fontSize = 24.sp,
                                                            color = Color.White,
                                                            letterSpacing = (-0.5).sp
                                                        )
                                                        Spacer(modifier = Modifier.height(2.dp))
                                                        Text(
                                                            text = if (viewModel.isHindi) "फार्माकोलॉजी गाइड" else "PHARMACOLOGY GUIDE",
                                                            fontWeight = FontWeight.Bold,
                                                            fontSize = 11.sp,
                                                            color = Color.White.copy(alpha = 0.85f),
                                                            letterSpacing = 1.2.sp
                                                        )
                                                    }

                                                    Box(
                                                        contentAlignment = Alignment.Center,
                                                        modifier = Modifier
                                                            .size(40.dp)
                                                            .clip(CircleShape)
                                                            .background(Color.White.copy(alpha = 0.18f))
                                                    ) {
                                                        Text(
                                                            text = "💊",
                                                            fontSize = 18.sp
                                                        )
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            },
                            bottomBar = {
                                NavigationBar(
                                    containerColor = MaterialTheme.colorScheme.surface,
                                    tonalElevation = 2.dp,
                                    modifier = Modifier.testTag("medico_bottom_nav_bar")
                                ) {
                                    NavigationBarItem(
                                        selected = viewModel.currentScreen == Screen.Home,
                                        onClick = {
                                            viewModel.currentScreen = Screen.Home
                                            viewModel.isHeaderChromeVisible = true
                                        },
                                        icon = {
                                            Icon(
                                                imageVector = Icons.Default.Home,
                                                contentDescription = "Home Tab Icon"
                                            )
                                        },
                                        label = {
                                            Text(text = if (viewModel.isHindi) "होम" else "Home")
                                        },
                                        modifier = Modifier.testTag("nav_tab_home")
                                    )

                                    NavigationBarItem(
                                        selected = viewModel.currentScreen == Screen.Calculator,
                                        onClick = {
                                            viewModel.currentScreen = Screen.Calculator
                                            viewModel.isHeaderChromeVisible = true
                                        },
                                        icon = {
                                            Icon(
                                                imageVector = Icons.Default.Calculate,
                                                contentDescription = "Calculator Tab Icon"
                                            )
                                        },
                                        label = {
                                            Text(text = if (viewModel.isHindi) "कैलकुलेटर" else "Calculator")
                                        },
                                        modifier = Modifier.testTag("nav_tab_calculator")
                                    )

                                    NavigationBarItem(
                                        selected = viewModel.currentScreen == Screen.Settings,
                                        onClick = {
                                            viewModel.currentScreen = Screen.Settings
                                            viewModel.isHeaderChromeVisible = true
                                        },
                                        icon = {
                                            Icon(
                                                imageVector = Icons.Default.Settings,
                                                contentDescription = "Settings Tab Icon"
                                            )
                                        },
                                        label = {
                                            Text(text = if (viewModel.isHindi) "सेटिंग्स" else "Settings")
                                        },
                                        modifier = Modifier.testTag("nav_tab_settings")
                                    )
                                }
                            },
                            modifier = Modifier.fillMaxSize()
                        ) { innerPadding ->
                            Surface(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(innerPadding)
                            ) {
                                // Silky smooth crossfade and slide transition between bottom tabs
                                AnimatedContent(
                                    targetState = viewModel.currentScreen,
                                    transitionSpec = {
                                        fadeIn(animationSpec = tween(220)) togetherWith fadeOut(animationSpec = tween(180))
                                    },
                                    label = "BottomNavScreenTransition",
                                    modifier = Modifier.fillMaxSize()
                                ) { screen ->
                                    when (screen) {
                                        Screen.Home -> HomeScreen(viewModel = viewModel)
                                        Screen.Calculator -> DosageCalculatorScreen(viewModel = viewModel)
                                        Screen.Settings -> SettingsScreen(viewModel = viewModel)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(text = "Hello $name!", modifier = modifier)
}
