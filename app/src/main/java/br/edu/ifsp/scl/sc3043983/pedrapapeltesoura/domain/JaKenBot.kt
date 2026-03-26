package br.edu.ifsp.scl.sc3043983.pedrapapeltesoura.domain

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import br.edu.ifsp.scl.sc3043983.pedrapapeltesoura.utils.Option

class JaKenBot(
    val name: String = "Bot",
    initialOption: Option = Option.ROCK,
    initialScore: Int = 0
) {
    var option by mutableStateOf(initialOption)
    var score by mutableIntStateOf(initialScore)

    fun play() {
        option = Option.entries.random()
    }
}