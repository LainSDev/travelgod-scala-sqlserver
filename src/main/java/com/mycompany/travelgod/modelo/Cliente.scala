package com.travelgod.modelo

case class Cliente(
    id: String,
    documento: String,
    nombres: String,
    apellidos: String,
    correo: String = "",
    telefono: String = ""
) {
  def nombreCompleto: String = s"$nombres $apellidos".trim
}