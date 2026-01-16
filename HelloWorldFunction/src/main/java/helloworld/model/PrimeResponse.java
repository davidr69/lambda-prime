package helloworld.model;

public class PrimeResponse {
	private Boolean prime;

	public Boolean getPrime() { return prime; }
	public void setPrime(Boolean prime) { this.prime = prime; }

	public String toString() {
		return "[prime=" + (prime ? "true" : "false") + "]";
	}
}
