package factorizationtree;

import java.math.BigInteger;
import java.util.LinkedList;
import java.util.List;

/**
 *
 * Transforms a number into a Factorization Tree, with divisors list.
 *
 * @author Andrzej Wysocki (neomahakala108@gmail.com)
 *
 **/
public class NumberFactored {

	// state.

	private static final String NUMBER_TO_FACTOR_MUST_BE_GREATER_THAN_0 = "number to factor must be greater than 0";
	private final BigInteger val;
	private final boolean useThreshold; // for checking if our number is prime, and perhaps for other uses.
	private final List<BigInteger> divisors = new LinkedList<BigInteger>();

	private boolean debugMode = false;

	// constructor methods.

	/**
	 * @author Andrzej Wysocki.
	 *
	 * @param v            number to factor.
	 *
	 * @param useThreshold to find factorization of number v, we do not need to
	 *                     check divisors below a value of sqrt(val). In these cases
	 *                     we stop looking for more divisors once the threshold
	 *                     value is reached.
	 *
	 * @throws IllegalArgumentException thrown when number to factor is less than 1.
	 */
	public NumberFactored(final BigInteger v, final boolean useThreshold, final boolean debugMode) {

		if (v == null || v.compareTo(BigInteger.ZERO) <= 0) {
			throw new IllegalArgumentException(NUMBER_TO_FACTOR_MUST_BE_GREATER_THAN_0);
		}

		this.val = v;
		this.useThreshold = useThreshold;
		this.debugMode = debugMode;
		this.initDivisors();
	}
	
	public NumberFactored(BigInteger v) {
		this.val = v;
		this.useThreshold = true;
		this.debugMode = false;
		
		this.initDivisors();
		
		BigInteger total = getTotal();
		BigInteger rest = getRest(total);
		
		if (debugMode) {
			System.out.println("rest = "+rest);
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
	public NumberFactored(final NumberFactored in) {
		this(in.val, in.useThreshold, in.debugMode);
	}

	// methods.

	public static boolean isPrimeNumber(BigInteger n) {
		NumberFactored num = new NumberFactored(n, true, false);
		return num.isPrimeNumber();
	}

	public BigInteger findLeastDivisor(BigInteger n) {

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

	public void initDivisors() {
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
				if (NumberFactored.isPrimeNumber(val)) {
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
	
	public BigInteger getTotal() {
		BigInteger result = BigInteger.ONE;
		for (BigInteger i : divisors) {
			result = result.multiply(i);
		}
		return result;
	}
	
	// for finding remaining last divisor after calculations with threshold set to true
	public BigInteger getRest(BigInteger total) {
		return val.divide(total);			
	}

	public BigInteger getVal() {
		return val;
	}

	public boolean isPrimeNumber() {
		for (BigInteger divisor : divisors) {
			if (!divisor.equals(BigInteger.ONE) && !divisor.equals(getVal())) {
				return false;
			}
		}

		return true;
	}

	public int getDivisorsAmount() {
		return divisors.size();
	}

	public StringBuilder getTreeAsStringBuilder() {

		final StringBuilder result = new StringBuilder();

		result.append(getVal());
		result.append(" number factored:\n");

		result.append(getTreeAsStringBuilder(1));

		return result;
	}

	public StringBuilder getGeneralStateAsStringBuilder(boolean cutBounds) {

		final StringBuilder result = new StringBuilder();

		result.append("General state:\n");

		result.append("  Use Threshold: ");
		result.append(useThreshold);
		result.append(";\n");

		result.append("  Cut Bounds: ");
		result.append(cutBounds);
		result.append(";\n");

		result.append(getDivisorsStateAsStringBuilder(cutBounds));

		return result;
	}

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

	public StringBuilder getClonedLocalDivisorsAsStringBuilder(final boolean cutBounds) {

		final List<BigInteger> localClonedDivisorsList = getClonedDivisorsList();

		final int amountOfDivisors = localClonedDivisorsList.size();

		final StringBuilder result = new StringBuilder();

		result.append("[");

		for (int i = 0; i < amountOfDivisors; i++) {

			result.append(" ");
			result.append(localClonedDivisorsList.get(i));

			if (i < amountOfDivisors - 1) {
				result.append(",");
			}
		}

		result.append(" ];\n");

		return result;
	}

	public StringBuilder getDivisorsStateAsStringBuilder(final boolean cutBounds) {

		final StringBuilder result = new StringBuilder();

		result.append("  Divisors amount: ");
		result.append(getClonedDivisorsList().size());
		result.append(";\n");

		result.append("  Divisors List: ");
		result.append(getClonedLocalDivisorsAsStringBuilder(cutBounds));

		return result;
	}

	public StringBuilder getDivisorsListAsStringBuilder(boolean cutBounds) {
		final StringBuilder result = new StringBuilder();
		result.append(getClonedLocalDivisorsAsStringBuilder(cutBounds));
		return result;
	}

	@Override
	public String toString() {

		StringBuilder result = new StringBuilder();

		result.append(getVal());

		return result.toString();
	}

	private StringBuilder getIndentedNumberToFactorAsStringBuilder(final BigInteger inputNumber,
			final int halfNumberOfSpaces) {

		final StringBuilder result = new StringBuilder();

		for (int i = 0; i < halfNumberOfSpaces; i++) {
			result.append("  ");
		}

		result.append(inputNumber);

		return result;
	}

	private StringBuilder getTreeAsStringBuilder(final int indent) {

		final StringBuilder result = new StringBuilder();

		for (final BigInteger divisor : this.divisors) {

			if (isPrimeNumber()) {

				result.append(getIndentedNumberToFactorAsStringBuilder(val, indent));

				result.append(" is a prime number;");
				result.append("\n");

				break;
			}

			if (divisor.equals(BigInteger.ONE) || divisor.equals(val)) {

				continue;
			}

			result.append(getIndentedNumberToFactorAsStringBuilder(val, indent));

			result.append('/');
			result.append(divisor);
			result.append('=');

			result.append(val.divide(divisor));

			result.append(";\n");

			result.append(new NumberFactored(val.divide(divisor)).getTreeAsStringBuilder(indent + 1));
		}

		return result;
	}
}
