package factorization;

import java.math.BigInteger;
import java.util.List;

public class FactorizationEntryPoint {

	// entry point.
	
	public static void main(String[] args) {
		BigInteger num = new BigInteger(""+121*127);
		Factorizator n1 = new Factorizator(num);
		
		List<BigInteger> divisors = n1.getClonedDivisorsList();
		System.out.println("For number: "+n1.getVal()+"\nDivisors List: " + divisors);
		
//		boolean useThreshold = false;
//		boolean cutBounds = true;
//		BigInteger num = new BigInteger(""+36*101);
//		BigInteger num = new BigInteger(""+108*108);
//		BigInteger num = new BigInteger(""+2*3*5471*191);
		
//		num = num.multiply(new BigInteger(""+5471));
//		BigInteger num = new BigInteger(""+1490789); // prime number
//		BigInteger num = new BigInteger("108");
//		BigInteger num = new BigInteger("433494437"); // prime number;
//		BigInteger num = new BigInteger("992142268");
//		BigInteger num = new BigInteger("99999999999999999999999999");
//		BigInteger num = new BigInteger(""+5471);
//		BigInteger num = new BigInteger("999999999999999999999999");
		
//		BigInteger fact = new BigInteger(""+3);
//		fact = fact.multiply(new BigInteger(""+3));
//		fact = fact.multiply(new BigInteger(""+11));
//		fact = fact.multiply(new BigInteger(""+53));
//		fact = fact.multiply(new BigInteger(""+79));
//		fact = fact.multiply(new BigInteger(""+859));
//		fact = fact.multiply(new BigInteger(""+265371653));
//		fact = fact.multiply(new BigInteger(""+1058313049));
//		
//		System.out.println("fact"+fact);
		
		
//		NumberFactored n = new NumberFactored(108, useThreshold);
//		 NumberFactored n = new NumberFactored(36*101, useThreshold);
//		 NumberFactored n1 = new NumberFactored(num, useThreshold, true);
//		 NumberFactored n1 = new NumberFactored(num);
		 
//		 BigInteger total = n1.getTotal();
//		 BigInteger rest = n1.getRest(total);
		 
//		 System.out.println("total = "+total);
		 
//		 System.out.println("rest = "+rest);
		 
//		 NumberFactored n = new NumberFactored(n1);
		 
		 

//		System.out.println(n.getGeneralStateAsStringBuilder(cutBounds));
//		List<BigInteger> divisors = n1.getClonedLocalDivisorsAsList(true);
//		System.out.println("Divisors List: " + divisors);
//		if (!rest.equals(BigInteger.ONE) && (!rest.equals(n1.getVal()))) {
//			divisors.add(rest);
//		}
//		System.out.println("Divisors list with rest: "+divisors);
		
//		System.out.println(n.getTreeAsStringBuilder());

//		System.out.println("FLD "+new NumberFactored(new BigInteger("16")).findLeastDivisor(new BigInteger(""+27)));
		
	}

}
