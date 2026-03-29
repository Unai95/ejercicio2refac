package org.example.project

import recursos.Baraja
import recursos.Carta


class SieteyMedia {

    private val baraja = Baraja()
    private val cartasJugador = mutableListOf<Carta>()
    private val cartasBanca = mutableListOf<Carta>()



    //Acabo de corregir esto, el ejercicio anterior lo subí con este fallo de lógica y no me di cuenta
    //que siempre me estaba repartiendo las mismas cartas porque no barajaba

    init {
        baraja.barajar()
    }

    fun valorCartas(cartas: List<Carta>): Double =
        cartas.sumOf {
            if (it.numero > 7) 0.5 else it.numero.toDouble()
        }

    fun pedirCartaJugador(): Carta {
        val carta= baraja.darCartas(1).first()
        cartasJugador.add(carta)
        return carta
    }


    //Como separamos en capas ahora InterfaceConsola necesita conocer la puntuacion actual y que
    //cartas tiene el jugador para mostrarlas por pantalla

    fun getCartasJugador(): List<Carta> =cartasJugador.toList()

    fun getValorJugador(): Double = valorCartas(cartasJugador)

    //método nuevo  que contiene la lógica automática de la banca

    fun jugarTurnoBanca(): List<Carta> {
        while (valorCartas(cartasBanca) < valorCartas(cartasJugador)) {
            val carta = baraja.darCartas(1).first()
            cartasBanca.add(carta)
        }
        return cartasBanca.toList()
    }

    //Lo mismo para llamar desde la interfaz

    fun getCartasBanca(): List<Carta> = cartasBanca.toList()


    fun getValorBanca(): Double = valorCartas(cartasBanca)
}