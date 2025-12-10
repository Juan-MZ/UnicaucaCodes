function aleatorio(min, max) {
    return Math.floor(Math.random() * (max - min + 1) + min)
}

function eleccion(jugada) {
    if (jugada == 1) {
        resultado = "🌑"
    } else if (jugada == 2) {
        resultado = "📰"
    } else if (jugada == 3) {
        resultado = "✂️"
    }
    return resultado
}

function combate(pc, jugador) {
    if (pc == jugador) {
        alert("EMPATE!!")
    } else if (jugador == 1 && pc == 3) {
        alert("ganaste")
        triunfos = triunfos + 1
    } else if (jugador == 2 && pc == 1) {
        alert("ganaste")
        triunfos = triunfos + 1
    } else if (jugador == 3 && pc == 2) {
        alert("ganaste")
        triunfos = triunfos + 1
    } else {
        alert("perdiste")
        perdidas = perdidas + 1
    }
}

var triunfos = 0
var perdidas = 0

while (triunfos < 3 && perdidas < 3) {
    let jugador = 0
    let pc = aleatorio(1, 3)

    jugador = prompt("Elige: 1 para piedra, 2 para papel, 3 para tijera")

    if (jugador != 0) {
        alert("Elegiste " + eleccion(jugador))
        alert("pc eligió " + eleccion(pc))
        combate(pc, jugador)
    } else {
        alert("Elegiste PERDER!")
    }
}

alert("trunfos: " + triunfos + " perdidas: " + perdidas)
