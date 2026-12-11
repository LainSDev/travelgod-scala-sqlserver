package com.travelgod.modelo

case class Reserva(
    id: String,
    clienteId: String,
    paqueteId: String,
    cantidad: Int,
    montoTotal: Double,
    estado: String = "PENDIENTE"
)