package travelgod.adaptativo.plugins.scala

import travelgod.adaptativo.api.{ContextoAdaptacion, ResultadoEstrategia, Strategy}

class EstrategiaPrecisa extends Strategy[Double, Double]:

  override def id(): String = "SCALA_PRECISA"

  override def supports(contexto: ContextoAdaptacion): Boolean =
    contexto.getCantidadElementos() >= 5 && contexto.getLatenciaMs() < 1500L

  override def execute(montoBase: Double): ResultadoEstrategia[Double] =
    val descuentoGrupo = 0.08 // 8% de ajuste preciso para grupos/lotes de 5 o más elementos
    val montoCalculado = BigDecimal(montoBase * (1.0 - descuentoGrupo))
      .setScale(2, BigDecimal.RoundingMode.HALF_UP)
      .toDouble

    new ResultadoEstrategia[Double](
      montoCalculado,
      id(),
      "Estrategia Scala aplicada: volumen >= 5 con latencia controlada"
    )