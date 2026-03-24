package br.edu.ifsp.scl.sc3043983.pedrapapeltesoura.ui.pages

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import br.edu.ifsp.scl.sc3043983.pedrapapeltesoura.R
import br.edu.ifsp.scl.sc3043983.pedrapapeltesoura.utils.GameMode

@Composable
fun SelectionScreen(modifier: Modifier, onGameStart: (GameMode) -> Unit) {
    Row(
        modifier = modifier.padding(16.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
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