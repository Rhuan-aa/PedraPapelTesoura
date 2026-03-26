package br.edu.ifsp.scl.sc3043983.pedrapapeltesoura.ui.pages

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import br.edu.ifsp.scl.sc3043983.pedrapapeltesoura.R
import br.edu.ifsp.scl.sc3043983.pedrapapeltesoura.utils.GameMode

@Composable
fun SelectionScreen(modifier: Modifier, onGameStart: (GameMode) -> Unit) {
    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Image(
            painter = painterResource(id = R.drawable.ic_logo),
            contentDescription = "Logo para o jogo",
            modifier = Modifier.size(250.dp)
        )
        Spacer(modifier = Modifier.size(32.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(
                onClick = { onGameStart(GameMode.TWO_PLAYERS) },
                modifier = Modifier.weight(1f)
            ) {
                Text(stringResource(R.string.two_players))
            }
            Button(
                onClick = { onGameStart(GameMode.THREE_PLAYERS) },
                modifier = Modifier.weight(1f)
            ) {
                Text(stringResource(R.string.three_players))
            }
        }
    }
}