package calculadora;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CalculadoraTest {

    private Calculadora calc;

    @BeforeEach
    void setUp() {
        calc = new Calculadora();
    }

    @Test
    void testSoma() {
        assertEquals(8, calc.soma(5, 3));
    }

    @Test
    void testSomaComNumeroNegativo() {
        assertEquals(2, calc.soma(5, -3));
    }

    @Test
    void testSubtracao() {
        assertEquals(2, calc.subtracao(5, 3));
    }

    @Test
    void testSubtracaoComResultadoNegativo() {
        assertEquals(-2, calc.subtracao(3, 5));
    }

    @Test
    void testMultiplicacao() {
        assertEquals(15, calc.multiplicacao(5, 3));
    }

    @Test
    void testMultiplicacaoPorZero() {
        assertEquals(0, calc.multiplicacao(5, 0));
    }

    @Test
    void testDivisao() {
        assertEquals(2, calc.divisao(6, 3));
    }

    @Test
    void testDivisaoPorZero() {
        assertThrows(ArithmeticException.class, () -> calc.divisao(5, 0));
    }

    @Test
    void testSomatoria() {
        assertEquals(15, calc.somatoria(5));
    }

    @Test
    void testSomatoriaComZero() {
        assertEquals(0, calc.somatoria(0));
    }

    @Test
    void testSomatoriaComNumeroNegativo() {
        assertEquals(0, calc.somatoria(-5));
    }

    @Test
    void testEhPositivo() {
        assertTrue(calc.ehPositivo(5));
    }

    @Test
    void testEhPositivoComZero() {
        assertTrue(calc.ehPositivo(0));
    }

    @Test
    void testEhPositivoComNumeroNegativo() {
        assertFalse(calc.ehPositivo(-5));
    }

    @Test
    void testComparaNumerosIguais() {
        assertEquals(0, calc.compara(5, 5));
    }

    @Test
    void testComparaPrimeiroMaior() {
        assertEquals(1, calc.compara(5, 3));
    }

    @Test
    void testComparaPrimeiroMenor() {
        assertEquals(-1, calc.compara(3, 5));
    }
}