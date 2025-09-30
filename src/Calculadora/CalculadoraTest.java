package Calculadora;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CalculadoraTest {

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		System.out.println("Before ALL");
	}

	@AfterAll
	static void tearDownAfterClass() throws Exception {
		System.out.println("After ALL");
	}

	@BeforeEach
	void setUp() throws Exception {
		System.out.println("Before Each");
	}

	@AfterEach
	void tearDown() throws Exception {
		System.out.println("After Each");
	}

	@Test
	void Sumatest() {
		int valorEsperado=3;
		int valorReal = Calculadora.suma(1, 2);
		assertEquals(valorEsperado, valorReal);
		
	}
	@Test
	void Restatest() {
		int valorEsperado=3;
		int valorReal = Calculadora.resta(4, 1);
		assertEquals(valorEsperado, valorReal);
	}
	@Test
	void Multiplicartest() {
		int valorEsperado=3;
		int valorReal = Calculadora.multiplicar(1, 3);
		assertEquals(valorEsperado, valorReal);
	}
	@Test
	void Dividirtest() {
		int valorEsperado=3;
		int valorReal = Calculadora.dividir(6, 2);
		assertEquals(valorEsperado, valorReal);
	}
	@Test
	void Dividirentre0test() {
		int valorEsperado=3;
		int valorReal = Calculadora.dividir(6, 0);
		assertEquals(valorEsperado, valorReal);
	}

}
