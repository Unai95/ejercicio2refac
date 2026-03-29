package org.example.project

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun App() {
    // Esto sustituye el InterfaceConsola
    val juego = remember { SieteyMedia() }

    // Estado de la UI que Compose necesita para redibujar la pantalla
    var cartasJugador by remember { mutableStateOf(juego.getCartasJugador()) }
    var valorJugador by remember { mutableStateOf(juego.getValorJugador()) }
    var cartasBanca by remember { mutableStateOf(juego.getCartasBanca()) }
    var valorBanca by remember { mutableStateOf(juego.getValorBanca()) }
    var mensaje by remember { mutableStateOf("") }
    var turnoTerminado by remember { mutableStateOf(false) }

    MaterialTheme {
        Column(modifier = Modifier.padding(16.dp)) {

            Text("SIETE Y MEDIA", fontSize = 24.sp)
            Spacer(modifier = Modifier.height(16.dp))

            // Cartas del jugador
            Text("Tus cartas: ${cartasJugador.joinToString(" ") { "(${it.palo}, ${it.numero})" }}")
            Text("Valor: $valorJugador")
            Spacer(modifier = Modifier.height(8.dp))

            // Cartas de la banca
            Text("Cartas banca: ${if (cartasBanca.isEmpty()) "?" else cartasBanca.joinToString(" ") { "(${it.palo}, ${it.numero})" }}")
            Text("Valor banca: ${if (cartasBanca.isEmpty()) "?" else valorBanca.toString()}")
            Spacer(modifier = Modifier.height(8.dp))

            Text("Valor de tus cartas: $valorJugador")
            Spacer(modifier = Modifier.height(16.dp))

            // Botones o mensaje final
            if (!turnoTerminado) {
                Row {
                    Button(onClick = {
                        juego.pedirCartaJugador()
                        cartasJugador = juego.getCartasJugador()
                        valorJugador = juego.getValorJugador()
                        if (valorJugador >= 7.5) {
                            juego.jugarTurnoBanca()
                            cartasBanca = juego.getCartasBanca()
                            valorBanca = juego.getValorBanca()
                            mensaje = if (valorJugador > 7.5) "Banca se pasó. ¡Ganas tú!"
                            else "Resultado calculado"
                            turnoTerminado = true
                        }
                    }) {
                        Text("Pedir carta")
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(onClick = {
                        juego.jugarTurnoBanca()
                        cartasBanca = juego.getCartasBanca()
                        valorBanca = juego.getValorBanca()
                        mensaje = when {
                            valorBanca > 7.5 -> "Banca se pasó. ¡Ganas tú!"
                            valorBanca >= valorJugador -> "Gana la banca."
                            else -> "¡Ganas tú!"
                        }
                        turnoTerminado = true
                    }) {
                        Text("Plantarse")
                    }
                }
            } else {
                Text(mensaje, fontSize = 18.sp)
            }
        }
    }
}