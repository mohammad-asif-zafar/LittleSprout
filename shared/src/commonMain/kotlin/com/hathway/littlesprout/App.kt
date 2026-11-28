package com.hathway.littlesprout

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Typography
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.hathway.littlesprout.di.AppContainer
import com.hathway.littlesprout.domain.model.AppSettings
import com.hathway.littlesprout.domain.model.MusicType
import com.hathway.littlesprout.navigation.BackHandler
import com.hathway.littlesprout.navigation.BottomNavigationBar
import com.hathway.littlesprout.navigation.NavItem
import com.hathway.littlesprout.navigation.Screen
import com.hathway.littlesprout.navigation.Screen.*
import com.hathway.littlesprout.presentation.alphabet.AlphabetScreen
import com.hathway.littlesprout.presentation.alphabet.AlphabetViewModel
import com.hathway.littlesprout.presentation.colors.ColorsScreen
import com.hathway.littlesprout.presentation.colors.ColorsViewModel
import com.hathway.littlesprout.presentation.dashboard.DashboardScreen
import com.hathway.littlesprout.presentation.dashboard.DashboardViewModel
import com.hathway.littlesprout.presentation.numbers.NumberDetailScreen
import com.hathway.littlesprout.presentation.numbers.NumbersScreen
import com.hathway.littlesprout.presentation.numbers.NumbersViewModel
import com.hathway.littlesprout.presentation.onboarding.OnboardingScreen
import com.hathway.littlesprout.presentation.onboarding.OnboardingViewModel
import com.hathway.littlesprout.presentation.splash.SplashScreen
import com.hathway.littlesprout.presentation.splash.SplashViewModel
import com.hathway.littlesprout.presentation.shapes.ShapesScreen
import com.hathway.littlesprout.presentation.shapes.ShapesViewModel
import com.hathway.littlesprout.presentation.animals.AnimalsScreen
import com.hathway.littlesprout.presentation.animals.AnimalsViewModel
import com.hathway.littlesprout.presentation.common_components.CommonItemScreen
import com.hathway.littlesprout.presentation.common_components.CommonViewModel
import com.hathway.littlesprout.presentation.common_components.ParentalGate
import com.hathway.littlesprout.presentation.music.MusicScreen
import com.hathway.littlesprout.presentation.music.MusicViewModel
import com.hathway.littlesprout.presentation.music.paino.PianoScreen
import com.hathway.littlesprout.presentation.music.paino.PianoViewModel
import com.hathway.littlesprout.presentation.music.drums.DrumsScreen
import com.hathway.littlesprout.presentation.music.drums.DrumsViewModel
import com.hathway.littlesprout.presentation.music.rhythm.RhythmScreen
import com.hathway.littlesprout.presentation.music.rhythm.RhythmViewModel
import com.hathway.littlesprout.presentation.music.SongListScreen
import com.hathway.littlesprout.presentation.music.MusicPlayerScreen
import com.hathway.littlesprout.presentation.parents.*
import com.hathway.littlesprout.presentation.util.CategoryConstants
import com.hathway.littlesprout.util.Constants
import com.hathway.littlesprout.util.getAppInfo
import com.hathway.littlesprout.util.getLinkLauncher

private val ltrTypography = Typography(
    displayLarge = TextStyle(textDirection = TextDirection.Ltr, textAlign = TextAlign.Left),
    displayMedium = TextStyle(textDirection = TextDirection.Ltr, textAlign = TextAlign.Left),
    displaySmall = TextStyle(textDirection = TextDirection.Ltr, textAlign = TextAlign.Left),
    headlineLarge = TextStyle(textDirection = TextDirection.Ltr, textAlign = TextAlign.Left),
    headlineMedium = TextStyle(textDirection = TextDirection.Ltr, textAlign = TextAlign.Left),
    headlineSmall = TextStyle(textDirection = TextDirection.Ltr, textAlign = TextAlign.Left),
    titleLarge = TextStyle(textDirection = TextDirection.Ltr, textAlign = TextAlign.Left),
    titleMedium = TextStyle(textDirection = TextDirection.Ltr, textAlign = TextAlign.Left),
    titleSmall = TextStyle(textDirection = TextDirection.Ltr, textAlign = TextAlign.Left),
    bodyLarge = TextStyle(textDirection = TextDirection.Ltr, textAlign = TextAlign.Left),
    bodyMedium = TextStyle(textDirection = TextDirection.Ltr, textAlign = TextAlign.Left),
    bodySmall = TextStyle(textDirection = TextDirection.Ltr, textAlign = TextAlign.Left),
    labelLarge = TextStyle(textDirection = TextDirection.Ltr, textAlign = TextAlign.Left),
    labelMedium = TextStyle(textDirection = TextDirection.Ltr, textAlign = TextAlign.Left),
    labelSmall = TextStyle(textDirection = TextDirection.Ltr, textAlign = TextAlign.Left)
)

@Composable
@Preview
fun App(appContainer: AppContainer? = null) {
    CompositionLocalProvider(
        LocalLayoutDirection provides LayoutDirection.Ltr
    ) {
        MaterialTheme(typography = ltrTypography) {
            var currentScreen by remember { mutableStateOf<Screen>(Screen.Splash) }
        var selectedNavItem by remember { mutableStateOf(NavItem.Home) }
        var showParentalGate by remember { mutableStateOf(false) }
        var pendingNavItem by remember { mutableStateOf<NavItem?>(null) }

        // Persistent ViewModels
        val numbersViewModel: NumbersViewModel = viewModel {
            NumbersViewModel(appContainer?.progressRepository)
        }
        val musicViewModel: MusicViewModel = viewModel {
            MusicViewModel(appContainer?.progressRepository, appContainer?.settingsRepository)
        }
        val pianoViewModel: PianoViewModel = viewModel {
            PianoViewModel(appContainer?.progressRepository, appContainer?.settingsRepository)
        }
        val drumsViewModel: DrumsViewModel = viewModel {
            DrumsViewModel(appContainer?.progressRepository, appContainer?.settingsRepository)
        }
        val rhythmViewModel: RhythmViewModel = viewModel {
            RhythmViewModel(appContainer?.progressRepository, appContainer?.settingsRepository)
        }
        val dashboardViewModel: DashboardViewModel = viewModel {
            DashboardViewModel(appContainer?.progressRepository)
        }

        val settingsViewModel: SettingsViewModel? = if (appContainer != null) {
            viewModel {
                SettingsViewModel(
                    appContainer.settingsRepository, appContainer.progressRepository
                )
            }
        } else null

        val progressViewModel: ProgressViewModel? = if (appContainer != null) {
            viewModel { ProgressViewModel(appContainer.progressRepository) }
        } else null

        val appSettings by settingsViewModel?.settings?.collectAsState() ?: remember { mutableStateOf(AppSettings()) }

        val isBackHandlerEnabled = showParentalGate || when (currentScreen) {
            is Screen.Main, is Screen.Splash -> false
            else -> true
        }

        BackHandler(enabled = isBackHandlerEnabled) {
            if (showParentalGate) {
                showParentalGate = false
                pendingNavItem = null
            } else {
                when (currentScreen) {
                    is Screen.Progress, is Screen.ForParents -> {
                        selectedNavItem = NavItem.Home
                        currentScreen = Screen.Main
                    }
                    is Screen.PrivacySafety -> currentScreen = Screen.ForParents
                    is Screen.PrivacyPolicy -> currentScreen = Screen.PrivacySafety
                    is Screen.ContentCredits -> currentScreen = Screen.ForParents
                    is Screen.ContactDeveloper -> currentScreen = Screen.ForParents
                    is Screen.AppInformation -> currentScreen = Screen.ForParents
                    is Screen.Settings -> currentScreen = Screen.ForParents
                    is Screen.Animals -> currentScreen = Screen.Main
                    is Screen.Alphabet -> currentScreen = Screen.Main
                    is Screen.Number -> currentScreen = Screen.Main
                    is Screen.NumberDetail -> {
                        numbersViewModel.clearSelection()
                        currentScreen = Screen.Number
                    }
                    is Screen.Colors -> currentScreen = Screen.Main
                    is Screen.Shapes -> currentScreen = Screen.Main
                    is Screen.Music -> currentScreen = Screen.Main
                    is Screen.Piano -> currentScreen = Screen.Music
                    is Screen.Drums -> currentScreen = Screen.Music
                    is Screen.Rhythm -> currentScreen = Screen.Music
                    is Screen.SongList -> currentScreen = Screen.Music
                    is Screen.MusicPlayer -> currentScreen = Screen.SongList
                    is Screen.Birds -> currentScreen = Screen.Main
                    is Screen.Fruits -> currentScreen = Screen.Main
                    is Screen.Vehicle -> currentScreen = Screen.Main
                    is Screen.BodyParts -> currentScreen = Screen.Main
                    is Screen.Professionals -> currentScreen = Screen.Main
                    is Screen.Dinosaurs -> currentScreen = Screen.Main
                    is Screen.Support -> currentScreen = Screen.ForParents
                    is Screen.SupportCheckout -> currentScreen = Screen.Support
                    is Screen.SupportSuccess -> currentScreen = Screen.SupportCheckout
                    is Screen.Onboarding -> currentScreen = Screen.Main
                    else -> {}
                }
            }
        }

        val showBottomBar = when (currentScreen) {
            is Screen.Main, is Screen.Progress, is Screen.ForParents -> true
            else -> false
        }

        Scaffold(
            bottomBar = {
                if (showBottomBar) {
                    BottomNavigationBar(
                        selectedItem = selectedNavItem, onItemSelected = { navItem ->
                            if (navItem == NavItem.Home) {
                                selectedNavItem = navItem
                                currentScreen = Screen.Main
                            } else {
                                pendingNavItem = navItem
                                showParentalGate = true
                            }
                        })
                }
            }) { paddingValues ->
            Box(modifier = Modifier.fillMaxSize().padding(bottom = if (showBottomBar) paddingValues.calculateBottomPadding() else 0.dp)) {
                if (showParentalGate) {
                    ParentalGate(
                        onDismiss = {
                            showParentalGate = false
                            pendingNavItem = null
                        },
                        onSuccess = {
                            showParentalGate = false
                            pendingNavItem?.let { navItem ->
                                selectedNavItem = navItem
                                currentScreen = when (navItem) {
                                    NavItem.Home -> Screen.Main
                                    NavItem.Progress -> Screen.Progress
                                    NavItem.Parents -> Screen.ForParents
                                }
                            }
                            pendingNavItem = null
                        }
                    )
                }
                when (currentScreen) {
                    is Screen.Splash -> {
                        val viewModel: SplashViewModel = viewModel { SplashViewModel() }
                        SplashScreen(
                            viewModel = viewModel, onSplashFinished = {
                                if (appSettings.isOnboardingCompleted) {
                                    currentScreen = Screen.Main
                                } else {
                                    currentScreen = Screen.Onboarding
                                }
                            })
                    }

                    is Screen.Onboarding -> {
                        val viewModel: OnboardingViewModel = viewModel { OnboardingViewModel() }
                        OnboardingScreen(
                            viewModel = viewModel, onOnboardingFinished = {
                                settingsViewModel?.completeOnboarding()
                                currentScreen = Screen.Main
                            })
                    }

                    is Screen.Main -> {
                        DashboardScreen(viewModel = dashboardViewModel, onAnimalsClick = {
                            currentScreen = Screen.Animals
                        }, onAlphabetClick = {
                            currentScreen = Screen.Alphabet
                        }, onNumbersClick = {
                            currentScreen = Screen.Number
                        }, onColorsClick = {
                            currentScreen = Screen.Colors
                        }, onShapesClick = {
                            currentScreen = Screen.Shapes
                        }, onMusicClick = {
                            currentScreen = Screen.Music
                        }, onBirdsClick = {
                            currentScreen = Screen.Birds
                        }, onFruitsClick = {
                            currentScreen = Screen.Fruits
                        }, onVehicleClick = {
                            currentScreen = Screen.Vehicle
                        }, onBodyPartsClick = {
                            currentScreen = Screen.BodyParts
                        }, onProfessionalsClick = {
                            currentScreen = Screen.Professionals
                        }, onDinosaursClick = {
                            currentScreen = Screen.Dinosaurs
                        }, onBannerClick = {}, onGoalClick = {}, onLetsGoClick = {})
                    }

                    is Screen.Progress -> {
                        if (progressViewModel != null) {
                            val progressData by progressViewModel.progress.collectAsState()
                            val totalActivities by progressViewModel.totalActivitiesExplored.collectAsState()
                            val songsPlayed by progressViewModel.songsPlayed.collectAsState()

                            ProgressScreen(
                                totalActivities = totalActivities,
                                songsPlayed = songsPlayed,
                                progressData = progressData,
                                onBackClick = {
                                    selectedNavItem = NavItem.Home
                                    currentScreen = Screen.Main
                                })
                        }
                    }

                    is Screen.ForParents -> {
                        val launcher = getLinkLauncher()
                        ForParentsScreen(
                            onBackClick = {
                            selectedNavItem = NavItem.Home
                            currentScreen = Screen.Main
                        },
                            onProgressClick = {
                                selectedNavItem = NavItem.Progress
                                currentScreen = Screen.Progress
                            },
                            onPrivacySafetyClick = { currentScreen = Screen.PrivacySafety },
                            onContentCreditsClick = { currentScreen = Screen.ContentCredits },
                            onContactDeveloperClick = { currentScreen = Screen.ContactDeveloper },
                            onWebsiteClick = { launcher.openUrl(Constants.WEBSITE_URL) },
                            onSettingsClick = { currentScreen = Screen.Settings },
                            onAppInformationClick = { currentScreen = Screen.AppInformation },
                            onSupportClick = { currentScreen = Screen.Support })
                    }

                    is Screen.PrivacySafety -> {
                        PrivacySafetyScreen(
                            onBackClick = { currentScreen = Screen.ForParents },
                            onPrivacyPolicyClick = { currentScreen = Screen.PrivacyPolicy })
                    }

                    is Screen.PrivacyPolicy -> {
                        PrivacyPolicyScreen(onBackClick = { currentScreen = Screen.PrivacySafety })
                    }

                    is Screen.Support -> {
                        SupportScreen(
                            onBackClick = { currentScreen = Screen.ForParents },
                            onSupportClick = { currentScreen = Screen.SupportCheckout }
                        )
                    }

                    is Screen.SupportCheckout -> {
                        SupportCheckoutScreen(
                            onBackClick = { currentScreen = Screen.Support },
                            onPaymentSuccess = { amount, method ->
                                currentScreen = Screen.SupportSuccess
                            }
                        )
                    }

                    is Screen.SupportSuccess -> {
                        SupportSuccessScreen(
                            onBackClick = { currentScreen = Screen.SupportCheckout },
                            onAwesomeClick = {
                                selectedNavItem = NavItem.Home
                                currentScreen = Screen.Main
                            }
                        )
                    }

                    is Screen.ContentCredits -> {
                        CreditsScreen(onBackClick = { currentScreen = Screen.ForParents })
                    }

                    is Screen.ContactDeveloper -> {
                        val launcher = getLinkLauncher()
                        ContactScreen(
                            onBackClick = { currentScreen = Screen.ForParents },
                            onEmailClick = {
                                launcher.sendEmail(
                                    Constants.SUPPORT_EMAIL, "Little Sprout Support"
                                )
                            },
                            onWebsiteClick = { launcher.openUrl(Constants.WEBSITE_URL) })
                    }

                    is Screen.AppInformation -> {
                        AppInfoScreen(
                            appInfo = getAppInfo(),
                            onBackClick = { currentScreen = Screen.ForParents })
                    }

                    is Screen.Settings -> {
                        if (settingsViewModel != null) {
                            val settings by settingsViewModel.settings.collectAsState()
                            SettingsScreen(
                                settings = settings,
                                onSoundChanged = { settingsViewModel.updateSoundEnabled(it) },
                                onMusicChanged = { settingsViewModel.updateMusicEnabled(it) },
                                onAutoPlayChanged = { settingsViewModel.updateAutoPlayEnabled(it) },
                                onQuietModeChanged = { settingsViewModel.updateQuietModeEnabled(it) },
                                onResetProgress = { settingsViewModel.resetProgress() },
                                onPrivacySafetyClick = { currentScreen = Screen.PrivacySafety },
                                onAboutClick = { currentScreen = Screen.AppInformation },
                                onBackClick = { currentScreen = Screen.ForParents })
                        }
                    }

                    is Screen.Animals -> {
                        val viewModel: AnimalsViewModel = viewModel {
                            AnimalsViewModel(appContainer?.progressRepository)
                        }
                        AnimalsScreen(viewModel = viewModel, onBackClick = {
                            currentScreen = Screen.Main
                        }, onHomeClick = {
                            currentScreen = Screen.Main
                        })
                    }

                    is Screen.Alphabet -> {
                        val viewModel: AlphabetViewModel = viewModel {
                            AlphabetViewModel(
                                appContainer?.progressRepository, appContainer?.settingsRepository
                            )
                        }
                        AlphabetScreen(viewModel = viewModel, onBackClick = {
                            currentScreen = Screen.Main
                        }, onHomeClick = {
                            currentScreen = Screen.Main
                        })
                    }

                    is Screen.Number -> {
                        NumbersScreen(viewModel = numbersViewModel, onBackClick = {
                            currentScreen = Screen.Main
                        }, onNumberClick = { index ->
                            numbersViewModel.selectNumber(index)
                            currentScreen = Screen.NumberDetail
                        })
                    }

                    is Screen.Colors -> {
                        val viewModel: ColorsViewModel = viewModel {
                            ColorsViewModel(
                                appContainer?.progressRepository, appContainer?.settingsRepository
                            )
                        }
                        ColorsScreen(viewModel = viewModel, onBackClick = {
                            currentScreen = Screen.Main
                        }, onHomeClick = {
                            currentScreen = Screen.Main
                        })
                    }

                    is Screen.Shapes -> {
                        val viewModel: ShapesViewModel = viewModel {
                            ShapesViewModel(
                                appContainer?.progressRepository, appContainer?.settingsRepository
                            )
                        }
                        ShapesScreen(viewModel = viewModel, onBackClick = {
                            currentScreen = Screen.Main
                        }, onHomeClick = {
                            currentScreen = Screen.Main
                        })
                    }

                    is Screen.Music -> {
                        MusicScreen(
                            viewModel = musicViewModel,
                            onBackClick = { currentScreen = Screen.Main },
                            onHomeClick = { currentScreen = Screen.Main },
                            onSongClick = { song -> currentScreen = MusicPlayer(song) },
                            onItemClick = { type ->
                                when (type) {
                                    MusicType.SING_ALONG -> currentScreen = Screen.SongList
                                    MusicType.PIANO -> currentScreen = Screen.Piano
                                    MusicType.DRUMS -> currentScreen = Screen.Drums
                                    MusicType.RHYTHM -> currentScreen = Screen.Rhythm
                                }
                            })
                    }

                    is Screen.Piano -> {
                        PianoScreen(
                            viewModel = pianoViewModel,
                            onBackClick = { currentScreen = Screen.Music }
                        )
                    }

                    is Screen.Drums -> {
                        DrumsScreen(
                            viewModel = drumsViewModel,
                            onBackClick = { currentScreen = Screen.Music }
                        )
                    }

                    is Screen.Rhythm -> {
                        RhythmScreen(
                            viewModel = rhythmViewModel,
                            onBackClick = { currentScreen = Screen.Music }
                        )
                    }

                    is Screen.Birds -> {
                        val viewModelBirds: CommonViewModel = viewModel {
                            CommonViewModel(
                                appContainer?.progressRepository, appContainer?.settingsRepository
                            )
                        }
                        val items by viewModelBirds.birdList.collectAsState()
                        val currentIndex by viewModelBirds.currentBirdIndex.collectAsState()
                        val isPlaying by viewModelBirds.isPlaying.collectAsState()

                        LaunchedEffect(Unit) {
                            viewModelBirds.playInitialAudio(CategoryConstants.BIRDS)
                        }

                        CommonItemScreen(
                            viewModel = viewModelBirds,
                            category = CategoryConstants.BIRDS,
                            items = items,
                            currentIndex = currentIndex,
                            isPlaying = isPlaying,
                            onPreviousClick = { viewModelBirds.previousItem(CategoryConstants.BIRDS) },
                            onNextClick = { viewModelBirds.nextItem(CategoryConstants.BIRDS) },
                            onBackClick = { currentScreen = Screen.Main },
                            onHomeClick = { currentScreen = Screen.Main },
                            onPlaySoundClick = { audioFile ->
                                viewModelBirds.toggleAudioPlayback(
                                    audioFile
                                )
                            })
                    }

                    is Screen.Fruits -> {
                        val viewModelFruits: CommonViewModel = viewModel {
                            CommonViewModel(
                                appContainer?.progressRepository, appContainer?.settingsRepository
                            )
                        }
                        val items by viewModelFruits.fruitsList.collectAsState()
                        val currentIndex by viewModelFruits.currentFruitIndex.collectAsState()
                        val isPlaying by viewModelFruits.isPlaying.collectAsState()

                        LaunchedEffect(Unit) {
                            viewModelFruits.playInitialAudio(CategoryConstants.FRUITS)
                        }

                        CommonItemScreen(
                            viewModel = viewModelFruits,
                            category = CategoryConstants.FRUITS,
                            items = items,
                            currentIndex = currentIndex,
                            isPlaying = isPlaying,
                            onPreviousClick = { viewModelFruits.previousItem(CategoryConstants.FRUITS) },
                            onNextClick = { viewModelFruits.nextItem(CategoryConstants.FRUITS) },
                            onBackClick = { currentScreen = Screen.Main },
                            onHomeClick = { currentScreen = Screen.Main },
                            onPlaySoundClick = { audioFile ->
                                viewModelFruits.toggleAudioPlayback(
                                    audioFile
                                )
                            })
                    }

                    is Screen.Vehicle -> {
                        val viewModelVehicle: CommonViewModel = viewModel {
                            CommonViewModel(
                                appContainer?.progressRepository, appContainer?.settingsRepository
                            )
                        }
                        val items by viewModelVehicle.vehicleList.collectAsState()
                        val currentIndex by viewModelVehicle.currentVehicleIndex.collectAsState()
                        val isPlaying by viewModelVehicle.isPlaying.collectAsState()

                        LaunchedEffect(Unit) {
                            viewModelVehicle.playInitialAudio(CategoryConstants.VEHICLE)
                        }

                        CommonItemScreen(
                            viewModel = viewModelVehicle,
                            category = CategoryConstants.VEHICLE,
                            items = items,
                            currentIndex = currentIndex,
                            isPlaying = isPlaying,
                            onPreviousClick = { viewModelVehicle.previousItem(CategoryConstants.VEHICLE) },
                            onNextClick = { viewModelVehicle.nextItem(CategoryConstants.VEHICLE) },
                            onBackClick = { currentScreen = Screen.Main },
                            onHomeClick = { currentScreen = Screen.Main },
                            onPlaySoundClick = { audioFile ->
                                viewModelVehicle.toggleAudioPlayback(
                                    audioFile
                                )
                            })
                    }

                    is Screen.BodyParts -> {
                        val viewModelBodyParts: CommonViewModel = viewModel {
                            CommonViewModel(
                                appContainer?.progressRepository, appContainer?.settingsRepository
                            )
                        }
                        val items by viewModelBodyParts.bodyPartsList.collectAsState()
                        val currentIndex by viewModelBodyParts.currentBodyPartsIndex.collectAsState()
                        val isPlaying by viewModelBodyParts.isPlaying.collectAsState()

                        LaunchedEffect(Unit) {
                            viewModelBodyParts.playInitialAudio(CategoryConstants.BODY_PARTS)
                        }

                        CommonItemScreen(
                            viewModel = viewModelBodyParts,
                            category = CategoryConstants.BODY_PARTS,
                            items = items,
                            currentIndex = currentIndex,
                            isPlaying = isPlaying,
                            onPreviousClick = { viewModelBodyParts.previousItem(CategoryConstants.BODY_PARTS) },
                            onNextClick = { viewModelBodyParts.nextItem(CategoryConstants.BODY_PARTS) },
                            onBackClick = { currentScreen = Screen.Main },
                            onHomeClick = { currentScreen = Screen.Main },
                            onPlaySoundClick = { audioFile ->
                                viewModelBodyParts.toggleAudioPlayback(
                                    audioFile
                                )
                            })
                    }

                    is Screen.Professionals -> {
                        val viewModelProfessionals: CommonViewModel = viewModel {
                            CommonViewModel(
                                appContainer?.progressRepository, appContainer?.settingsRepository
                            )
                        }
                        val items by viewModelProfessionals.professionalsList.collectAsState()
                        val currentIndex by viewModelProfessionals.currentProfessionalsIndex.collectAsState()
                        val isPlaying by viewModelProfessionals.isPlaying.collectAsState()

                        LaunchedEffect(Unit) {
                            viewModelProfessionals.playInitialAudio(CategoryConstants.PROFESSIONALS)
                        }

                        CommonItemScreen(
                            viewModel = viewModelProfessionals,
                            category = CategoryConstants.PROFESSIONALS,
                            items = items,
                            currentIndex = currentIndex,
                            isPlaying = isPlaying,
                            onPreviousClick = { viewModelProfessionals.previousItem(CategoryConstants.PROFESSIONALS) },
                            onNextClick = { viewModelProfessionals.nextItem(CategoryConstants.PROFESSIONALS) },
                            onBackClick = { currentScreen = Screen.Main },
                            onHomeClick = { currentScreen = Screen.Main },
                            onPlaySoundClick = { audioFile ->
                                viewModelProfessionals.toggleAudioPlayback(
                                    audioFile
                                )
                            })
                    }

                    is Screen.Dinosaurs -> {
                        val viewModelDinosaurs: CommonViewModel = viewModel {
                            CommonViewModel(
                                appContainer?.progressRepository, appContainer?.settingsRepository
                            )
                        }
                        val items by viewModelDinosaurs.dinosaursList.collectAsState()
                        val currentIndex by viewModelDinosaurs.currentDinosaursIndex.collectAsState()
                        val isPlaying by viewModelDinosaurs.isPlaying.collectAsState()

                        LaunchedEffect(Unit) {
                            viewModelDinosaurs.playInitialAudio(CategoryConstants.DINOSAURS)
                        }

                        CommonItemScreen(
                            viewModel = viewModelDinosaurs,
                            category = CategoryConstants.DINOSAURS,
                            items = items,
                            currentIndex = currentIndex,
                            isPlaying = isPlaying,
                            onPreviousClick = { viewModelDinosaurs.previousItem(CategoryConstants.DINOSAURS) },
                            onNextClick = { viewModelDinosaurs.nextItem(CategoryConstants.DINOSAURS) },
                            onBackClick = { currentScreen = Screen.Main },
                            onHomeClick = { currentScreen = Screen.Main },
                            onPlaySoundClick = { audioFile ->
                                viewModelDinosaurs.toggleAudioPlayback(
                                    audioFile
                                )
                            })
                    }

                    is Screen.NumberDetail -> {
                        NumberDetailScreen(viewModel = numbersViewModel, onBackClick = {
                            currentScreen = Screen.Number
                        }, onHomeClick = {
                            numbersViewModel.clearSelection()
                            currentScreen = Screen.Main
                        })
                    }

                    is Screen.SongList -> {
                        SongListScreen(viewModel = musicViewModel, onBackClick = {
                            currentScreen = Screen.Music
                        }, onSongClick = { song ->
                            currentScreen = MusicPlayer(song)
                        }, onHomeClick = {
                            currentScreen = Screen.Main
                        })
                    }

                    is Screen.MusicPlayer -> {
                        val screen = currentScreen as Screen.MusicPlayer
                        MusicPlayerScreen(
                            viewModel = musicViewModel, song = screen.song, onBackClick = {
                                currentScreen = Screen.SongList
                            })
                    }

                    Screen.Rhythm -> TODO()
                }
            }
        }
    }
}
}
