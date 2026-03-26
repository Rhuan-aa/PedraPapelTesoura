package br.edu.ifsp.scl.sc3043983.pedrapapeltesoura.ui.pages

import FloatingImage
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import br.edu.ifsp.scl.sc3043983.pedrapapeltesoura.R
import br.edu.ifsp.scl.sc3043983.pedrapapeltesoura.domain.JaKenBot
import br.edu.ifsp.scl.sc3043983.pedrapapeltesoura.ui.widget.CardButton
import br.edu.ifsp.scl.sc3043983.pedrapapeltesoura.utils.GameMode
import br.edu.ifsp.scl.sc3043983.pedrapapeltesoura.utils.Option

@Composable
fun GameScreen(modifier: Modifier, gameMode: GameMode) {
    var playerScore by remember { mutableIntStateOf(0) }
    var playerOption by remember { mutableStateOf<Option?>(null) }
    var winnerMessage by remember { mutableStateOf<String?>(null) }
    var bots by remember {
        mutableStateOf(
            if (gameMode == GameMode.TWO_PLAYERS) {
                listOf(JaKenBot())
            } else {
                listOf(JaKenBot("Bot 1"), JaKenBot("Bot 2"))
            }
        )
    }

    fun isWinner() {
        val winners = mutableListOf<String>()
        if (playerScore >= 10){
            winners.add("Player")
        }
        bots.forEach { bot ->
            if (bot.score >= 10) {
                winners.add(bot.name)
            }
        }
        if (winners.isNotEmpty()) {
            winnerMessage = winners.joinToString()
        }
    }

    fun playBots (option : Option) {
        playerOption = option
        bots.forEach { bot ->
            bot.play()
            if (option.beats(bot.option)) {
                playerScore++
            } else if (bot.option.beats(option)){
                bot.score++
            }
        }
        isWinner()
    }

    Column (
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row (
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(text = stringResource(R.string.score, "Player", playerScore))
            bots.forEach { bot ->
                Text(text = stringResource(R.string.score, bot.name, bot.score))
            }
        }
        Box(
            modifier = Modifier.weight(1f).fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            if (playerOption != null) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceEvenly,
                    modifier = Modifier.fillMaxSize()
                ) {
                    Row(horizontalArrangement = Arrangement.spacedBy(32.dp)) {
                        bots.forEach { bot ->
                            FloatingImage(
                                imageRes = getDrawableForOption(bot.option),
                                modifier = Modifier.size(80.dp)
                            )
                        }
                    }

                    FloatingImage(
                        imageRes = getDrawableForOption(playerOption!!),
                        modifier = Modifier.size(120.dp),
                        tintColor = MaterialTheme.colorScheme.onSecondary.copy(alpha = 0.4f)
                    )
                }
            }
        }
        Row (
            modifier = Modifier.weight(0.5f),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ){
            CardButton(
                imageRes = R.drawable.ic_rock,
                onClick = { playBots(Option.ROCK) },
                modifier = Modifier.weight(1f)
            )
            CardButton(
                imageRes = R.drawable.ic_paper,
                onClick = { playBots(Option.PAPER) },
                modifier = Modifier.weight(1f)
            )
            CardButton(
                imageRes = R.drawable.ic_scissors,
                onClick = { playBots(Option.SCISSORS) },
                modifier = Modifier.weight(1f)
            )
        }
        if (winnerMessage != null) {
            AlertDialog(
                onDismissRequest = { },
                containerColor = MaterialTheme.colorScheme.onPrimary,
                titleContentColor = MaterialTheme.colorScheme.primary,
                textContentColor = MaterialTheme.colorScheme.primary,

                title = { Text(text = "Fim de Jogo!") },
                text = { Text(text = "Vencedor(es): $winnerMessage") },
                confirmButton = {
                    Button(
                        onClick = {
                            playerScore = 0
                            bots.forEach { bot ->
                                bot.score = 0
                            }
                            winnerMessage = null
                            playerOption = null
                        }
                    ) {
                        Text("Jogar Novamente")
                    }
                }
            )
        }
    }
}

@Composable
fun getDrawableForOption(option: Option): Int {
    return when (option) {
        Option.ROCK -> R.drawable.ic_rock
        Option.PAPER -> R.drawable.ic_paper
        Option.SCISSORS -> R.drawable.ic_scissors
    }
}