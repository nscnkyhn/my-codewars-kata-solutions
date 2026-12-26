package NarcissistsNumber;

public class NumberUtils {

    public static boolean isNarcissistic(int number) {
        String[] digits = String.valueOf(number).split("");
        int sums = 0;
        for (int i = 0; i < digits.length; i++) {
            sums += Math.pow(Integer.valueOf(digits[i]), digits.length);
        }
        return sums == number;
    }
}
