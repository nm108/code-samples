package factorization;

import java.math.BigInteger;

public class FactorizationEntryPoint {

	// entry point.
	public static void main(String[] args) {
		final BigInteger num = new BigInteger(""+108*127);
		final Factorizator f = new Factorizator(num);
		
		System.out.println("For number: " + f.getVal());
		System.out.println("Divisors List: " + f.getClonedDivisorsList());		
	}

}
