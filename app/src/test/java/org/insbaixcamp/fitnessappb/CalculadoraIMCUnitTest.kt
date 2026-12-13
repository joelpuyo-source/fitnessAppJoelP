package org.insbaixcamp.fitnessappb

import org.insbaixcamp.fitnessappb.utils.CalculadoraIMC
import org.junit.Assert.assertEquals
import org.junit.Test

class CalculadoraIMCUnitTest {

    @Test
    fun calculaIMC_pes70Alcada170_retorn2422() {
        // Arrange
        val pes = 70.0
        val alcada = 170

        // Act
        val resultat = CalculadoraIMC.calcularIMC(pes, alcada)

        // Assert
        assertEquals(24.22, resultat, 0.01)
    }

    @Test
    fun calculaIMC_pes85Alcada180_retorn2623() {
        // Arrange
        val pes = 85.0
        val alcada = 180

        // Act
        val resultat = CalculadoraIMC.calcularIMC(pes, alcada)

        // Assert
        assertEquals(26.23, resultat, 0.01)
    }

    @Test
    fun calculaIMC_pes60Alcada170_arrodoneixDosDecimals() {
        // Arrange
        val pes = 60.0
        val alcada = 170

        // Act
        val resultat = CalculadoraIMC.calcularIMC(pes, alcada)

        // Assert
        assertEquals(20.76, resultat, 0.01)
    }

    @Test
    fun calculaIMC_pesZero_retornZero() {
        // Arrange
        val pes = 0.0
        val alcada = 170

        // Act
        val resultat = CalculadoraIMC.calcularIMC(pes, alcada)

        // Assert
        assertEquals(0.0, resultat, 0.0)
    }

    @Test
    fun calculaIMC_alcadaZero_retornZero() {
        // Arrange
        val pes = 70.0
        val alcada = 0

        // Act
        val resultat = CalculadoraIMC.calcularIMC(pes, alcada)

        // Assert
        assertEquals(0.0, resultat, 0.0)
    }

    @Test
    fun calculaIMC_alcadaNegativa_retornZero() {
        // Arrange
        val pes = 70.0
        val alcada = -170

        // Act
        val resultat = CalculadoraIMC.calcularIMC(pes, alcada)

        // Assert
        assertEquals(0.0, resultat, 0.0)
    }

    @Test
    fun calculaIMC_pesNegatiu_retornZero() {
        // Arrange
        val pes = -70.0
        val alcada = 170

        // Act
        val resultat = CalculadoraIMC.calcularIMC(pes, alcada)

        // Assert
        assertEquals(0.0, resultat, 0.0)
    }
}
