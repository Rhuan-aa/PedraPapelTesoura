package br.edu.ifsp.scl.sc3043983.pedrapapeltesoura.ui.pages

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import br.edu.ifsp.scl.sc3043983.pedrapapeltesoura.R
import br.edu.ifsp.scl.sc3043983.pedrapapeltesoura.domain.JaKenBot
import br.edu.ifsp.scl.sc3043983.pedrapapeltesoura.utils.GameMode
import br.edu.ifsp.scl.sc3043983.pedrapapeltesoura.utils.Option

@Composable
fun GameScreen(modifier: Modifier, gameMode: GameMode) {
    var playerScore by remember { mutableIntStateOf(0) }
    var playerOption by remember { mutableStateOf<Option?>(null) }
    var bots by remember {
        mutableStateOf(
            if (gameMode == GameMode.TWO_PLAYERS) {
                listOf(JaKenBot())
            } else {
                listOf(JaKenBot(), JaKenBot())
            }
        )
    }

    Column (
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row {
            Text(text = stringResource(R.string.score, playerScore))
            bots.forEach { bot ->
                Text(text = stringResource(R.string.score, bot.score))
            }
        }
        Box(
            modifier = Modifier.weight(1f)
        ){

        }
        Row {
            Text("Botões de Jogada")
        }
    }
}