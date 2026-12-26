package OperationsOnSequences;
import java.math.BigInteger;
import java.util.Arrays;

public class ProdSeq {

    public static void main() {
        int[] a1 = {2, 1, 3, 4};
        solve(a1);
    }

    public static BigInteger[] solve(int[] arr) {
        BigInteger[] bigs = Arrays.stream(arr)
                          .mapToObj(BigInteger::valueOf)
                          .toArray(BigInteger[]::new);
        do {
            BigInteger ac = bigs[0].multiply(bigs[2]);
            BigInteger bd = bigs[1].multiply(bigs[3]);
            BigInteger ad = bigs[0].multiply(bigs[3]);
            BigInteger bc = bigs[1].multiply(bigs[2]);
            bigs[0] = ac.add(bd);
            bigs[1] = ad.subtract(bc);
            for (int i = 4; i < bigs.length; i++) {
                bigs[i-2] = bigs[i];
            }
            bigs = Arrays.copyOf(bigs, bigs.length - 2);
        } while (bigs.length >= 4);
        return new BigInteger[] {bigs[0].abs(), bigs[1].abs()};
    }
}
