import java.util.*;
import java.math.*;

class Solution {
    public static void main(String []argh){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        
        for (int i = 0; i < t; i++) {

            String val = sc.next();
            try {
                BigInteger num = new BigInteger(val);

                boolean fits = false;

                BigInteger byteMin = BigInteger.valueOf(Byte.MIN_VALUE);
                BigInteger byteMax = BigInteger.valueOf(Byte.MAX_VALUE);

                BigInteger shortMin = BigInteger.valueOf(Short.MIN_VALUE);
                BigInteger shortMax = BigInteger.valueOf(Short.MAX_VALUE);

                BigInteger intMin = BigInteger.valueOf(Integer.MIN_VALUE);
                BigInteger intMax = BigInteger.valueOf(Integer.MAX_VALUE);

                BigInteger longMin = BigInteger.valueOf(Long.MIN_VALUE);
                BigInteger longMax = BigInteger.valueOf(Long.MAX_VALUE);

                // Check each type
                if (num.compareTo(byteMin) >= 0 && num.compareTo(byteMax) <= 0) fits = true;
                if (num.compareTo(shortMin) >= 0 && num.compareTo(shortMax) <= 0) fits = true;
                if (num.compareTo(intMin) >= 0 && num.compareTo(intMax) <= 0) fits = true;
                if (num.compareTo(longMin) >= 0 && num.compareTo(longMax) <= 0) fits = true;

                if (!fits) {
                    System.out.println(val + " can't be fitted anywhere.");
                } else {
                    System.out.println(val + " can be fitted in:");
                    if (num.compareTo(byteMin) >= 0 && num.compareTo(byteMax) <= 0)
                        System.out.println("* byte");
                    if (num.compareTo(shortMin) >= 0 && num.compareTo(shortMax) <= 0)
                        System.out.println("* short");
                    if (num.compareTo(intMin) >= 0 && num.compareTo(intMax) <= 0)
                        System.out.println("* int");
                    if (num.compareTo(longMin) >= 0 && num.compareTo(longMax) <= 0)
                        System.out.println("* long");
                }

            } catch (Exception e) {
                System.out.println(val + " can't be fitted anywhere.");
            }
        }
    }
}
