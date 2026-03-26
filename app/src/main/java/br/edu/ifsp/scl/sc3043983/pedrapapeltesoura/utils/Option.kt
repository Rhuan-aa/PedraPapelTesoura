package br.edu.ifsp.scl.sc3043983.pedrapapeltesoura.utils

enum class Option {
    ROCK,
    PAPER,
    SCISSORS;

    fun beats(other: Option): Boolean {
        return when (this) {
            ROCK -> other == Option.SCISSORS
            PAPER -> other == Option.ROCK
            SCISSORS -> other == Option.PAPER
        }
    }
}