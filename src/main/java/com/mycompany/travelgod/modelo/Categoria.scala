package com.travelgod.modelo

import scala.beans.BeanProperty

/**
 * Clase que representa una Categoría de paquete turístico.
 */
case class Categoria(
    @BeanProperty var codigo: String,
    @BeanProperty var nombre: String,
    @BeanProperty var descripcion: String
) {
  // Constructor vacío equivalente a Categoria() en Java
  def this() = this("", "", "")

  override def toString: String = nombre
}