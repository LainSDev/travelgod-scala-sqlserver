package com.travelgod.modelo

import scala.beans.BeanProperty

/**
 * Clase que representa un Usuario del sistema.
 */
case class Usuario(
    @BeanProperty var usuario: String,
    @BeanProperty var contrasena: String
) {
  def this() = this("", "")
}