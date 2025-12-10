let ataqueJugador
let ataqueEnemigo

let vidasEnemigo = 3
let vidasJugador = 3

let resultadoCombate

function iniciarJuego() {
    let sectionSeleccionarAtaque = document.getElementById('seleccionar-ataque')
    sectionSeleccionarAtaque.style.display = 'none'

    let botonMascotaJugador = document.getElementById('boton-mascota')

    botonMascotaJugador.addEventListener('click', seleccionarMascotaJugador)

    let botonFuego = document.getElementById('boton-fuego')
    botonFuego.addEventListener('click',ataqueFuego)
    let botonAgua = document.getElementById('boton-agua')
    botonAgua.addEventListener('click',ataqueAgua)
    let botonHielo = document.getElementById('boton-hielo')
    botonHielo.addEventListener('click',ataqueHielo)

    let botonReiniciar = document.getElementById('boton-reiniciar')
    botonReiniciar.style.display = 'none'
    botonReiniciar.addEventListener('click',reiniciarJuego)
}

function combate() {
    let spanVidasJugador = document.getElementById('vidas-jugador')
    let spanVidasEnemigo = document.getElementById('vidas-enemigo')

    if(ataqueJugador == ataqueEnemigo) {
        resultadoCombate = 'EMPATE ⬜'
    } else if(ataqueJugador=='AGUA' && ataqueEnemigo == 'FUEGO') {
        resultadoCombate = 'GANASTE 🎉'
        vidasEnemigo--
        spanVidasEnemigo.innerHTML = vidasEnemigo
    } else if(ataqueJugador=='FUEGO' && ataqueEnemigo == 'HIELO') {
        resultadoCombate = 'GANASTE 🎉'
        vidasEnemigo--
        spanVidasEnemigo.innerHTML = vidasEnemigo
    } else if(ataqueJugador=='HIELO' && ataqueEnemigo == 'AGUA') {
        resultadoCombate = 'GANASTE 🎉'
        vidasEnemigo--
        spanVidasEnemigo.innerHTML = vidasEnemigo
    } else {
        resultadoCombate = 'PERDISTE ❌'
        vidasJugador--
        spanVidasJugador.innerHTML = vidasJugador
    }

    crearMensaje()
    revisarVidas()
}

function ataqueFuego() {
    ataqueJugador = 'FUEGO'
    ataqueAleatorioEnemigo()
}

function ataqueAgua() {
    ataqueJugador = 'AGUA'
    ataqueAleatorioEnemigo()
}

function ataqueHielo() {
    ataqueJugador = 'HIELO'
    ataqueAleatorioEnemigo()
}

function ataqueAleatorioEnemigo() {
    let ataque = aleatorio(1,3)

    if(ataque == 1) {
        ataqueEnemigo = 'FUEGO'
    } else if(ataque == 2) {
        ataqueEnemigo = 'AGUA'
    } else if(ataque == 3) {
        ataqueEnemigo = 'HIELO'
    }

    combate()
}

function revisarVidas() {
    if(vidasEnemigo == 0) {
        crearMensajeFinal("FELICITACIONES!! Ganaste :)")
    } else if(vidasJugador == 0) {
        crearMensajeFinal("Lo siento, perdiste :(")
    }
}

function crearMensaje() {

    let sectionMensajes = document.getElementById('resultado')

    let parrafo = document.createElement('p')
    parrafo.innerHTML = 'Tu mascota atacó con '+ataqueJugador+', la mascota del enemigo atacó con '+ataqueEnemigo+' -'+resultadoCombate
    
    sectionMensajes.appendChild(parrafo)
}

function crearMensajeFinal(resultadoFinal) {

    let sectionMensajes = document.getElementById('mensajes')

    let parrafo = document.createElement('p')
    parrafo.innerHTML = resultadoFinal
    
    sectionMensajes.appendChild(parrafo)

     let botonFuego = document.getElementById('boton-fuego')
    botonFuego.disabled = true
    let botonAgua = document.getElementById('boton-agua')
    botonAgua.disabled = true
    let botonHielo = document.getElementById('boton-hielo')
    botonHielo.disabled = true

    let botonReiniciar = document.getElementById('boton-reiniciar')
    botonReiniciar.style.display = 'block'
}

function getMascota() {
    let resultado = ""

    if(document.getElementById("hipodoge").checked) {
        resultado = "Hipodoge"
    } else if (document.getElementById("capipepo").checked) {
        resultado = "Capipepo"
    } else if (document.getElementById("ratigueya").checked) {
        resultado = "Ratigueya"
    } else if (document.getElementById("langostelvis").checked) {
        resultado = "Langostelvis"
    } else if (document.getElementById("tucapalma").checked) {
        resultado = "Tucapalma"
    } else if (document.getElementById("pydos").checked) {
        resultado = "Pydos"
    }

    return resultado;
}

function getMascotaAleatoria() {

    let mascota = aleatorio(1,6)
    let resultado = ""

    if(mascota == 1) {
        resultado = "Hipodoge"
    } else if (mascota == 2) {
        resultado = "Capipepo"
    } else if (mascota == 3) {
        resultado = "Ratigueya"
    } else if (mascota == 4) {
        resultado = "Langostelvis"
    } else if (mascota == 5) {
        resultado = "Tucapalma"
    } else if (mascota == 6) {
        resultado = "Pydos"
    }

    return resultado;
}

function seleccionarMascotaJugador() {
    let mascota = getMascota()
    let spanMascotaJugador = document.getElementById('mascota-jugador')

    if(mascota!=""){
        spanMascotaJugador.innerHTML = mascota
        seleccionarMascotaEnemigo()

        let botonMascotaJugador = document.getElementById('boton-mascota')
         botonMascotaJugador.disabled = true
    } else {
        alert("Advertencia: por favor seleccione una de las mascotas para continuar")
    }
}

function seleccionarMascotaEnemigo() {
    let sectionSeleccionarMascota = document.getElementById('seleccionar-mascota')
    sectionSeleccionarMascota.style.display = 'none'
    
    let sectionSeleccionarAtaque = document.getElementById('seleccionar-ataque')
    sectionSeleccionarAtaque.style.display = 'flex'

    let mascota = getMascotaAleatoria()
    let spanMascotaEnemigo = document.getElementById('mascota-enemigo')

    if(mascota!=""){
        spanMascotaEnemigo.innerHTML = mascota
    }
}

function aleatorio(min, max) {
    return Math.floor(Math.random() * (max - min + 1) + min)
}

function reiniciarJuego() {
    location.reload()
}

window.addEventListener('load', iniciarJuego)
