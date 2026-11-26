package ud03;

import java.math.BigInteger;

public class PruebaMCD {
    public static void main(String[] args) {
        BigInteger a = new BigInteger("24");
        BigInteger b = new BigInteger("16");

        BigInteger gcd = a.gcd(b);
        System.out.println(gcd); // 8
    }
}
