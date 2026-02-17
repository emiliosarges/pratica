package br.com.pratica;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ErrorCollector;
import org.junit.rules.ExpectedException;

public class CalculadoraTest {
	
	private Calculadora calc;
	
	@Before
	public void setup() {
		calc = new Calculadora();
	}

	@Test
	public void testSomar() {
		int resultado = calc.somar(10, 10);
		assertThat(resultado, is(20));
	}
	
	
	@Test
	public void testSubtrair() {
		int resultado = calc.subtrair(10, 5);
		assertThat(resultado, is(5));
	}
	
	@Test
	public void testMultiplicar()	{
		int resultado = calc.multiplicar(2, 5);
		assertThat(resultado, is(10));
	}
	
	@Test
	public void testDividir() {
		int resultado = calc.dividir(10, 2);
		assertThat(resultado, is(5));
	}
	
	@Test
	public void testDividirPorZero() {
	    try {
	        calc.dividir(10, 0);
	        Assert.fail("Deveria lançar IllegalArgumentException");
	    } catch (IllegalArgumentException e) {
	        assertThat(e.getMessage(), is("Divisao por zero"));
	    }
	}	
}

