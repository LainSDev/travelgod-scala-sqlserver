package com.travelgod.modelo

case class Usuario(
    id: String,
    username: String,
    rol: String,
    activo: Boolean = true
)