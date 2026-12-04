package factorization;

import java.math.BigInteger;
import java.util.LinkedList;
import java.util.List;

/**
 *
 * Class responsible for finding divisors list for a given number.
 *
 * @author Andrzej Wysocki (neomahakala108@gmail.com)
 *
 **/
public class Factorizator {

	// constants.

	private static final String NUMBER_TO_FACTOR_MUST_BE_GREATER_THAN_0 = "number to factor must be greater than 0";

	// state.

	private final BigInteger val;
	private final boolean useThreshold; // for checking if our number is prime, and perhaps for other uses.
	private final List<BigInteger> divisors = new LinkedList<BigInteger>();

	private boolean debugMode = false;

	// constructor methods.

	/**
	 * @author Andrzej Wysocki.
	 *
	 * @param v number to factor.
	 * 
	 */
	public Factorizator(BigInteger v) {
		
		if (v == null || v.compareTo(BigInteger.ZERO) <= 0) {
			throw new IllegalArgumentException(NUMBER_TO_FACTOR_MUST_BE_GREATER_THAN_0);
		}
		
		this.val = v;
		this.useThreshold = true;
		this.debugMode = false;

		this.initDivisors();

		BigInteger total = getTotal();
		BigInteger rest = getRest(total);

		if (debugMode) {
			System.out.println("rest = " + rest);
		}

		if (!rest.equals(BigInteger.ONE) && (!rest.equals(val))) {
			divisors.add(rest);
		}
	}

	/**
	 * Copy constructor.
	 *
	 * @param in object to copy.
	 */
	public Factorizator(final Factorizator in) {
		this(in.val, in.useThreshold, in.debugMode);
	}

	/**
	 * @author Andrzej Wysocki.
	 *
	 * @param v            number to factor.
	 *
	 * @param useThreshold to find factorization of number v, we do not need to
	 *                     check divisors above a value of sqrt(val). In these cases
	 *                     we stop looking for more divisors once the threshold
	 *                     value is reached. We might need to add one remaining
	 *                     factor of multiplication still.
	 * @param debugMode    if true, we spam user with debug messages.
	 *
	 * @throws IllegalArgumentException thrown when number to factor is less than 1.
	 */
	private Factorizator(final BigInteger v, final boolean useThreshold, final boolean debugMode) {

		if (v == null || v.compareTo(BigInteger.ZERO) <= 0) {
			throw new IllegalArgumentException(NUMBER_TO_FACTOR_MUST_BE_GREATER_THAN_0);
		}

		this.val = v;
		this.useThreshold = useThreshold;
		this.debugMode = debugMode;
		this.initDivisors();
	}

	// static convenience methods.

	public static boolean isPrimeNumber(BigInteger n) {
		Factorizator num = new Factorizator(n, true, false);
		return num.isPrimeNumber();
	}

	public static BigInteger findLeastDivisor(BigInteger n) {

		if (n.compareTo(BigInteger.ZERO) <= 0) {
			throw new IllegalArgumentException(NUMBER_TO_FACTOR_MUST_BE_GREATER_THAN_0);
		}

		BigInteger limit = n;

		BigInteger i = BigInteger.ONE;

		while (i.compareTo(limit) <= 0) {

			i = i.add(BigInteger.ONE);

			if (n.mod(i).equals(BigInteger.ZERO)) {
				return i;
			}
		}

		return i;
	}

	// methods.
	
	public BigInteger getVal() {
		return val;
	}

	public int getDivisorsAmount() {
		return divisors.size();
	}

	/**
	 * @author Andrzej Wysocki (neomahakala108@gmail.com)
	 * 
	 * @return List of Divisors for number val.
	 */
	public List<BigInteger> getClonedDivisorsList() {
		final boolean cutBounds = true;
		final int amount = this.getDivisorsAmount();

		final List<BigInteger> result = new LinkedList<BigInteger>();

		for (int i = 0; i < amount; i++) {

			if ((divisors.get(i).equals(val) || divisors.get(i).equals(BigInteger.ONE)) && cutBounds) {

				continue;
			}

			final BigInteger num = divisors.get(i);

			result.add(num);
		}

		return result;
	}

	@Override
	public String toString() {

		StringBuilder result = new StringBuilder();

		result.append("Val = " + getVal()+"\n");
		result.append("Divisors = " + divisors);

		return result.toString();
	}

	// private methods.

	private void initDivisors() {
		if (val.compareTo(BigInteger.ZERO) <= 0) {
			throw new IllegalArgumentException(NUMBER_TO_FACTOR_MUST_BE_GREATER_THAN_0);
		}

		// checking for divisors for prime numers can be expensive time-wise, so we
		// check if number is prime first.
		if (!useThreshold) {
			if (val.isProbablePrime(16)) {
				if (debugMode) {
					System.out.println(val + " is probably a prime number ... checking to be sure ...");
				}
				if (Factorizator.isPrimeNumber(val)) {
					if (debugMode) {
						System.out.println(val + " is prime number");
					}
					return;
				}
			} else {
				System.out.println(val + " is not a prime number");
			}
		}

		if (debugMode && useThreshold) {
			System.out.println("using threshold, skipping the prime number check");
		}

		BigInteger limit = useThreshold ? val.sqrt() : val;
		BigInteger n = findLeastDivisor(val);
		BigInteger total = BigInteger.ONE;

		for (; total.compareTo(val) < 0
				&& n.compareTo(limit) <= 0; total = total.multiply(n), n = findLeastDivisor(val.divide(total))) {
			divisors.add(n);
		}

	}

	private BigInteger getTotal() {
		BigInteger result = BigInteger.ONE;
		for (BigInteger i : divisors) {
			result = result.multiply(i);
		}
		return result;
	}

	private boolean isPrimeNumber() {
		for (BigInteger divisor : divisors) {
			if (!divisor.equals(BigInteger.ONE) && !divisor.equals(getVal())) {
				return false;
			}
		}

		return true;
	}
	
	// for finding remaining last divisor after calculations
	// with threshold set to true
	private BigInteger getRest(BigInteger total) {
		return val.divide(total);
	}


}
