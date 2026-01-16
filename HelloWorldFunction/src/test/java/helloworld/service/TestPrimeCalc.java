package helloworld.service;

import org.junit.Test;

import static org.junit.Assert.*;

public class TestPrimeCalc {
	@Test
	public void test_negative() {
		PrimeCalc primeCalc = new PrimeCalc();
		assertThrows(RuntimeException.class, () -> primeCalc.isPrime(-6));
	}

	@Test
	public void test_0() {
		PrimeCalc primeCalc = new PrimeCalc();
		assertThrows(RuntimeException.class, () -> primeCalc.isPrime(0));
	}

	@Test
	public void test_23() {
		PrimeCalc primeCalc = new PrimeCalc();
		boolean resp = primeCalc.isPrime(23);
		assertTrue(resp);
	}

	@Test
	public void test_729() {
		PrimeCalc primeCalc = new PrimeCalc();
		boolean resp = primeCalc.isPrime(729);
		assertFalse(resp);
	}
}
