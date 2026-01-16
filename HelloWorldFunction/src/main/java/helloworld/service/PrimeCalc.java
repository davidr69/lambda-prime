package helloworld.service;

public class PrimeCalc implements PrimeCalcInterface {
	public boolean isPrime(long num) {
		if(num < 1) {
			throw new RuntimeException("Number is not a positive integer");
		}
		double sqrt = Math.sqrt(num);

		boolean prime = true;

		for(int i = 2; i <= (long) sqrt; i++) {
			if(num % i == 0) {
				prime = false;
				break;
			}
		}
		return prime;
	}
}
