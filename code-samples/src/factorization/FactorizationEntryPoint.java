package factorization;

import java.math.BigInteger;
import java.util.List;

public class FactorizationEntryPoint {

	// entry point.
	public static void main(String[] args) {
		BigInteger num = new BigInteger(""+108*127);
		Factorizator n1 = new Factorizator(num);
		
		List<BigInteger> divisors = n1.getClonedDivisorsList();
		System.out.println("For number: "+n1.getVal()+"\nDivisors List: " + divisors);		
	}

}
