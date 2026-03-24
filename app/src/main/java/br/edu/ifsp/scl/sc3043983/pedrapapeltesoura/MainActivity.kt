package br.edu.ifsp.scl.sc3043983.pedrapapeltesoura

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import br.edu.ifsp.scl.sc3043983.pedrapapeltesoura.ui.pages.GameScreen
import br.edu.ifsp.scl.sc3043983.pedrapapeltesoura.ui.pages.SelectionScreen
import br.edu.ifsp.scl.sc3043983.pedrapapeltesoura.ui.theme.PedraPapelTesouraTheme
import br.edu.ifsp.scl.sc3043983.pedrapapeltesoura.utils.GameMode

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            NavHost(navController = navController, startDestination = "selection") {
                composable("selection") {
                    SelectionScreen(
                        modifier = Modifier.fillMaxSize(),
                        onGameStart = { gameMode ->
                            navController.navigate("game/${gameMode.name}")
                        }
                    )
                }
                composable("game/{gameMode}") { backStackEntry ->
                    val modeString = backStackEntry.arguments?.getString("gameMode")
                    val selectedMode = modeString?.let { GameMode.valueOf(it) }
                        ?: GameMode.TWO_PLAYERS
                    GameScreen(
                        modifier = Modifier.fillMaxSize(),
                        gameMode = selectedMode
                    )
                }

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SelectionScreenPreview() {
    PedraPapelTesouraTheme {
        SelectionScreen(modifier = Modifier.fillMaxSize(),onGameStart = {})
    }
}