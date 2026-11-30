package org.insbaixcamp.fitnessappb
import androidx.compose.ui.unit.Constraints.Companion.Infinity
import org.insbaixcamp.fitnessappb.utils.CalculadoraIMC
import org.junit.Assert.*
import org.junit.Test


class CalculadoraIMCUnitTest {
    @Test
    fun testCalculadoraIMC(){
        var pes = 70.0
        var alçada = 170
        var imc = CalculadoraIMC.calcularIMC(pes, alçada)
        assertEquals(24.22, imc, 0.01)
    }

    @Test
    fun testCalculadoraIMCLimit() {
        var pes = 100.0
        var alçada = 0
        var imc = CalculadoraIMC.calcularIMC(pes, alçada)
        assertEquals(expected = Infinity, actual = imc, delta = 0.01)
    }
    }
}