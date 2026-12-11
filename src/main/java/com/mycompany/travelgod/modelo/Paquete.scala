package com.travelgod.modelo

case class Paquete(
    id: String,
    codigo: String,
    nombre: String,
    origen: String,
    destino: String,
    precioBase: Double,
    cuposDisponibles: Int,
    categoriaId: String
) {
  def calcularTotalConImpuesto(tasaImpuesto: Double): Double =
    precioBase * (1.0 + tasaImpuesto)
}