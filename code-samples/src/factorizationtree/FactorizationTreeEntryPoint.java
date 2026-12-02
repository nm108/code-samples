package factorizationtree;

import java.math.BigInteger;
import factorizationtree.NumberFactored;

public class FactorizationTreeEntryPoint {

	// entry point.
	
	public static void main(String[] args) {
		boolean useThreshold = false;
		boolean cutBounds = true;
//		BigInteger num = new BigInteger(""+36*101);
//		BigInteger num = new BigInteger(""+108*108);
//		BigInteger num = new BigInteger(""+102);
//		BigInteger num = new BigInteger("108");
		BigInteger num = new BigInteger("103");
//		BigInteger num = new BigInteger("999999999999999999999999");
		
		
		System.out.println(num+" is prime number = "+ NumberFactored.isPrimeNumber(num));

//		NumberFactored n = new NumberFactored(108, useThreshold);
//		 NumberFactored n = new NumberFactored(36*101, useThreshold);
		 NumberFactored n1 = new NumberFactored(num, useThreshold);
		 NumberFactored n = new NumberFactored(n1);

//		System.out.println(n.getGeneralStateAsStringBuilder(cutBounds));
		System.out.println("Divisors List: " + n.getClonedLocalDivisorsAsList(cutBounds));
//		System.out.println(n.getTreeAsStringBuilder());

//		System.out.println("FLD "+new NumberFactored(new BigInteger("16")).findLeastDivisor(new BigInteger(""+27)));
		
	}

}
