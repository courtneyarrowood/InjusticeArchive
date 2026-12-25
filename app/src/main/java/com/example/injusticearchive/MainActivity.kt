package com.example.injusticearchive

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.sp
import com.example.injusticearchive.ui.theme.InjusticeArchiveTheme
import androidx.compose.runtime.DisposableEffect

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            InjusticeArchiveTheme {

                var isSignedIn by remember {
                    mutableStateOf(GoogleAuthHelper.isSignedIn())
                }

                if (isSignedIn) {

                    DisposableEffect(Unit) {


                        val listener =
                            ChallengeCloudRepository.observeConfiguration(
                                onConfigReceived = { config ->
                                    ChallengeConfigStore.update(config)
                                },
                                onStatus = { status ->
                                    android.util.Log.d("ChallengeCloud", status)
                                }
                            )

                        val onlineBattleListener =
                            OnlineBattleCloudRepository.observeConfiguration { config ->
                                OnlineBattleConfigStore.update(config)
                            }

                        val breakthroughListener =
                            BreakthroughCloudRepository.observeConfiguration { config ->
                                BreakthroughConfigStore.update(config)
                            }

                        val phantomZoneListener =
                            PhantomZoneCloudRepository.observeConfiguration { config ->
                                PhantomZoneConfigStore.update(config)
                            }

                        val survivorListener =
                            SurvivorCloudRepository.observeConfiguration { config ->
                                SurvivorConfigStore.update(config)
                            }

                        val signInBonusListener =
                            SignInBonusCloudRepository.observeConfiguration { config ->
                                SignInBonusConfigStore.update(config)
                            }

                        onDispose {
                            listener.remove()
                            onlineBattleListener.remove()
                            breakthroughListener.remove()
                            phantomZoneListener.remove()
                            survivorListener.remove()
                            signInBonusListener.remove()
                        }
                    }
                    InjusticeArchiveApp()

                } else {

                    SignInScreen(
                        activity = this@MainActivity,
                        onSignInSuccess = {
                            isSignedIn = true
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun InjusticeArchiveApp() {
    var selectedTab by remember { mutableStateOf("Home") }
    var selectedSchedulePage by remember {mutableStateOf<String?>(null)}

    Scaffold(
        bottomBar = {
            NavigationBar {
                listOf("Home", "Characters", "Schedule", "Gear", "Search", "Obtain").forEach { tab ->
                    NavigationBarItem(
                        selected = selectedTab == tab,
                        onClick = { selectedTab = tab },
                        label = {
                            Text(
                                text = tab,
                                fontSize = 10.sp,
                                maxLines = 1,
                                softWrap = false,
                                overflow = TextOverflow.Ellipsis
                            )
                        },
                        icon = { NavIcon(tab, selectedTab == tab) }
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            contentAlignment = Alignment.TopCenter
        ) {
            when (selectedTab) {
                "Home" -> HomeScreen()

                "Characters" -> CharacterScreen()

                "Schedule" ->
                    when (selectedSchedulePage) {
                        "Challenge" -> ChallengeScheduleScreen(onBack = {selectedSchedulePage = null})
                        "Breakthrough" -> BreakthroughScheduleScreen(onBack = {selectedSchedulePage = null})
                        "Phantom Zone" -> PhantomZoneScheduleScreen(onBack = {selectedSchedulePage = null})
                        "Online Battle" -> OnlineBattleScheduleScreen(onBack = {selectedSchedulePage = null})
                        "Survivor" -> SurvivorScheduleScreen(onBack = {selectedSchedulePage = null})
                        "Sign-In Bonus" -> SignInBonusScheduleScreen(onBack = {selectedSchedulePage = null})
                        else -> ScheduleScreen(onChallengeClick = {selectedSchedulePage = "Challenge"},
                            onBreakthroughClick = {selectedSchedulePage = "Breakthrough"},
                            onPhantomZoneClick = { selectedSchedulePage = "Phantom Zone" },
                            onOnlineBattleClick = {selectedSchedulePage = "Online Battle"},
                            onSurvivorClick = {selectedSchedulePage = "Survivor"},
                            onSignInBonusClick = {selectedSchedulePage = "Sign-In Bonus"},
                        )
                    }

                "Gear" -> GearScreen()

                "Search" -> SearchScreen()

                "Obtain" -> ObtainMethodScreen()

                else -> "Injustice Archive"
            }
        }
    }
}