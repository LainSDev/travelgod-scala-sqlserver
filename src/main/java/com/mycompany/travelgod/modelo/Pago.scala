package com.travelgod.modelo

case class Pago(
    id: String,
    reservaId: String,
    monto: Double,
    metodoPago: String,
    estado: String = "PAGADO"
)