package com.travelgod.modelo

import scala.beans.BeanProperty

/**
 * Clase que representa un Cliente.
 */
case class Cliente(
    @BeanProperty var dni: String,
    @BeanProperty var nombres: String,
    @BeanProperty var apellidos: String,
    @BeanProperty var fechaNacimiento: String,
    @BeanProperty var direccion: String,
    @BeanProperty var telefono: String,
    @BeanProperty var correo: String,
    @BeanProperty var nacionalidad: String,
    @BeanProperty var numeroPasaporte: String
) {
  def this() = this("", "", "", "", "", "", "", "", "")

  override def toString: String = s"$nombres $apellidos"
}