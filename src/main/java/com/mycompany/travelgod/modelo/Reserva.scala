package com.travelgod.modelo

import scala.beans.BeanProperty

/**
 * Clase que representa una Reserva.
 */
case class Reserva(
    @BeanProperty var idReserva: String,
    @BeanProperty var dniCliente: String,
    @BeanProperty var codigoPaquete: String,
    @BeanProperty var cantidadPersonas: Int,
    @BeanProperty var montoTotal: Double,
    @BeanProperty var estado: String // "Pendiente", "Pagado"
) {
  def this() = this("", "", "", 0, 0.0, "")
}