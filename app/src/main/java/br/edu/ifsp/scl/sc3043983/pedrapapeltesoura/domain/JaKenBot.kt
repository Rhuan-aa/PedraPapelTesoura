package br.edu.ifsp.scl.sc3043983.pedrapapeltesoura.domain

import br.edu.ifsp.scl.sc3043983.pedrapapeltesoura.utils.Option


class JaKenBot(var name: String = "Bot", var option: Option = Option.ROCK, var score: Int = 0) {
    fun play() {
        option = Option.entries.random()
    }
}