package LagrangeSumOfFourSquares;

import java.math.BigInteger;

public class FourSquares {
  public static BigInteger[] GetRepresentation(BigInteger n) {

    BigInteger[] result = new BigInteger[4];
    result[0] = BigInteger.ZERO;
    result[1] = BigInteger.ZERO;
    result[2] = BigInteger.ZERO;
    result[3] = BigInteger.ZERO;

    if (n.compareTo(BigInteger.ZERO) == 0) {
      return result;
    }

    BigInteger[] sqrts = n.sqrtAndRemainder();
    if (sqrts[1].compareTo(BigInteger.ZERO) == 0) {
      result[0] = sqrts[0];
      return result;
    }

    result[0] = n.sqrt();
    result[1] = n.subtract(calculateSumOfFourSquares(result)).sqrt();
    result[2] = n.subtract(calculateSumOfFourSquares(result)).sqrt();
    result[3] = n.subtract(calculateSumOfFourSquares(result)).sqrt();

    BigInteger sumOfSquares = calculateSumOfFourSquares(result);
    do {
      result[0] = result[0].subtract(BigInteger.ONE);
      result[1] = BigInteger.ZERO;
      result[2] = BigInteger.ZERO;
      result[3] = BigInteger.ZERO;
      result[1] = n.subtract(calculateSumOfFourSquares(result)).sqrt();
      result[2] = n.subtract(calculateSumOfFourSquares(result)).sqrt();
      result[3] = n.subtract(calculateSumOfFourSquares(result)).sqrt();
      
      sumOfSquares = calculateSumOfFourSquares(result);
    }
    while (n.compareTo(sumOfSquares) != 0);

    return result;

  }

  public static BigInteger calculateSumOfFourSquares(BigInteger[] digits) {
      return digits[0].pow(2).add(digits[1].pow(2).add(digits[2].pow(2).add(digits[3].pow(2))));
  }
}
