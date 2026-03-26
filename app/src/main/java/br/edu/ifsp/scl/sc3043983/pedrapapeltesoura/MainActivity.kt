package br.edu.ifsp.scl.sc3043983.pedrapapeltesoura

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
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
        setContent {
            PedraPapelTesouraTheme {
                Surface (
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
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
    }
}

@Preview(showBackground = true)
@Composable
fun SelectionScreenPreview() {
    PedraPapelTesouraTheme {
        Surface (
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            SelectionScreen(modifier = Modifier.fillMaxSize(), onGameStart = {})
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GameScreenPreview() {
    PedraPapelTesouraTheme {
        Surface (
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            GameScreen(modifier = Modifier.fillMaxSize(), gameMode = GameMode.TWO_PLAYERS)
        }
    }
}