package com.example.saiyanpedia

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.displayCutout
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.ui.Modifier
import com.example.saiyanpedia.character.presentation.character_list.CharacterListViewModel
import com.example.saiyanpedia.core.navigation.AdaptiveCharacterListDetailPane
import com.example.saiyanpedia.ui.theme.SaiyanpediaTheme
import com.example.saiyanpedia.ui.util.DeviceConfiguration

class MainActivity : ComponentActivity() {
    private val viewmodel: CharacterListViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SaiyanpediaTheme {
//                val state by viewmodel.state.collectAsStateWithLifecycle()

//                CharacterListScreen(
//                    state = state.value,
//                    modifier = Modifier,
//                    onAction = {}
//                )

//                CharacterDetailScreen(
//                    state = CharacterListState(
//                        selectedCharacter = previewCharacter
//                    )
//                )


                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    contentWindowInsets = WindowInsets.statusBars
                ) { innerPadding ->
                    val rootModifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .background(MaterialTheme.colorScheme.primary)
                        .consumeWindowInsets(WindowInsets.navigationBars)

                    val windowSizeClass = currentWindowAdaptiveInfo().windowSizeClass
                    val deviceConfiguration = DeviceConfiguration.fromWindowSizeClass(windowSizeClass)
                    when(deviceConfiguration) {
                        DeviceConfiguration.MOBILE_PORTRAIT,
                        DeviceConfiguration.TABLET_PORTRAIT,
                        DeviceConfiguration.DESKTOP -> {
                            AdaptiveCharacterListDetailPane(
                                modifier = rootModifier,
                                viewModel = CharacterListViewModel()
                            )
                        }
                        DeviceConfiguration.MOBILE_LANDSCAPE,
                        DeviceConfiguration.TABLET_LANDSCAPE -> {
                            AdaptiveCharacterListDetailPane(
                                modifier = rootModifier.windowInsetsPadding(WindowInsets.displayCutout),
                                viewModel = CharacterListViewModel()
                            )
                        }
                    }
                }
            }
        }
    }
}
