package com.cotidiana.data

import java.util.concurrent.TimeUnit

data class Quote(val texto: String, val autor: String)

// Frases breves de autores latinoamericanos reconocidos, parafraseadas/atribuidas de forma general.
object Quotes {

    val lista = listOf(
        Quote("La vida no es la que uno vivió, sino la que uno recuerda para contarla.", "Gabriel García Márquez"),
        Quote("Solo se puede comprender de verdad aquello que se ha amado.", "Ernesto Sabato"),
        Quote("Uno elige el pesar, entre las muchas maneras de resolver el sinsentido de vivir.", "Julio Cortázar"),
        Quote("Yo no sé de nadie que haya sentido en carne propia lo que es la eternidad, salvo quizá en el insomnio o en la fiebre.", "Jorge Luis Borges"),
        Quote("Todo lo que se hace con auténtico amor, se hace más allá del bien y del mal.", "Isabel Allende"),
        Quote("La memoria del corazón elimina los malos recuerdos y magnifica los buenos.", "Gabriel García Márquez"),
        Quote("El hombre es un animal que busca sentido, aunque sea inventándolo.", "Octavio Paz"),
        Quote("Escribir es una manera de vivir dos veces.", "Mario Vargas Llosa"),
        Quote("La verdadera patria del escritor es su infancia.", "Julio Cortázar"),
        Quote("Nada se parece tanto a la felicidad como el instante que la precede.", "Jorge Luis Borges"),
        Quote("Todo hombre debe ser capaz de todas las ideas.", "Jorge Luis Borges"),
        Quote("El futuro todavía está por escribirse y depende de todos nosotros.", "Isabel Allende"),
        Quote("La soledad es el precio que hay que pagar por haber nacido en este país tan bello y triste a la vez.", "Ernesto Sabato"),
        Quote("Ser joven y no ser revolucionario es una contradicción hasta biológica.", "Julio Cortázar"),
        Quote("Uno no escribe sobre lo que sabe, sino sobre lo que le duele.", "Mario Vargas Llosa")
    )

    /**
     * Devuelve una frase fija según el día del año, de modo que se mantenga
     * igual durante 24 horas y cambie automáticamente al día siguiente.
     */
    fun fraseDelDia(): Quote {
        val diasDesdeEpoch = TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis())
        val indice = (diasDesdeEpoch % lista.size).toInt()
        return lista[indice]
    }
}
