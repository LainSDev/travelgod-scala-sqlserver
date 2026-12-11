package com.travelgod.modelo

import scala.beans.BeanProperty

/**
 * Clase que representa un Paquete Turístico.
 * Contiene todos los detalles y la disponibilidad de un tour u oferta de viaje.
 */
case class Paquete(
    @BeanProperty var codigo: String,
    @BeanProperty var nombre: String,
    @BeanProperty var idCategoria: String,
    @BeanProperty var destino: String,
    @BeanProperty var duracion: Int, // Días
    @BeanProperty var incluye: String,
    @BeanProperty var precio: Double,
    @BeanProperty var cupoMaximo: Int,
    @BeanProperty var fechaSalida: String,
    @BeanProperty var observaciones: String,
    @BeanProperty var cupoActual: Int
) {
  def this() = this("", "", "", "", 0, "", 0.0, 0, "", "", 0)

  override def toString: String = s"$nombre (S/$precio)"
}