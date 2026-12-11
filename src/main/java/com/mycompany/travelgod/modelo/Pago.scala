package com.travelgod.modelo

import scala.beans.BeanProperty

/**
 * Clase que representa un Pago.
 */
case class Pago(
    @BeanProperty var idPago: String,
    @BeanProperty var idReserva: String,
    @BeanProperty var fecha: String,
    @BeanProperty var monto: Double,
    @BeanProperty var metodoPago: String
) {
  def this() = this("", "", "", 0.0, "")
}