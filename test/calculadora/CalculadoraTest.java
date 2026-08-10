package calculadora;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Classe para teste da calculadora")
public class CalculadoraTest {
	
	private Calculadora calc;
	
	@BeforeEach
	public void inicializa() {
		calc = new Calculadora();
	}
	
	@DisplayName("Testa a soma de dois n�meros")
	@Test
	public void testSomaDoisNumeros() {
		int soma = calc.soma(4, 5);		
		Assertions.assertEquals(9, soma);		
	}
	
	@Test
	public void testDivisaoDoisNumeros() {
		int divisao = calc.divisao(8, 4);
		assertTrue(divisao == 2);
	}
	
	@Test
	public void testDivisaoPorZero() {
		try {
			int divisao = calc.divisao(8, 0);
			fail("Exce��o n�o lan�ada");
		}catch (ArithmeticException e) {
			assertEquals("/ by zero", e.getMessage());
		}		
	}
	
	@Test
	public void testDivisaoPorZeroComAssertThrows() {
		assertThrows(ArithmeticException.class,
				() -> calc.divisao(8, 0));
	}
	
	@Test
	public void testSubtracao() {
		int subtracao = calc.subtracao(33, 15);
		Assertions.assertEquals(18, subtracao);
	}
	
	@Test
	public void testMultiplicacao() {
		int multiplicacao = calc.multiplicacao(7,8);
		Assertions.assertEquals(56, multiplicacao);
	}
	
	@Test
	public void testSomatoria() {
		int somatoria = calc.somatoria(7);
		Assertions.assertEquals(28, somatoria);
	}
	
	@Test
	public void testEhPositivo() {
		Assertions.assertTrue(calc.ehPositivo(43));
	}
	
	@Test
	public void testComparaIguais() {
		Assertions.assertEquals(0, calc.compara(12, 12));
	}
	
	@Test
	public void testComparaMaior( ) {
		Assertions.assertEquals(1, calc.compara(26, 3));
	}
	
	@Test
	public void testComparaMenor() {
		Assertions.assertEquals(-1, calc.compara(3, 21));
	}
}
