package com.iessanalberto.dam2.appvioleta.data

data class Pregunta (
    var pregunta: String,
    var respuestas: List<String>,
    // En un futuro, hacerlo con el objeto Respuesta
//    var respuesta: List<Respuesta>,
    var respuestaUnica: Boolean
)