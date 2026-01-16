package helloworld.mocks;

import helloworld.service.PrimeCalcInterface;

import java.util.Random;

public class MockPrimeCalc implements PrimeCalcInterface {
	@Override
	public boolean isPrime(long num) {
		return new Random().nextDouble() >= 0.5;
	}
}
