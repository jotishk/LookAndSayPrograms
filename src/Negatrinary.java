public class Negatrinary {

    public static String toNegativeBase(int n, int base) {


        if (n == 0) return "0";

        StringBuilder sb = new StringBuilder();
        int b = -base;

        while (n != 0) {
            int remainder = n % b;

            if (remainder < 0) {
                remainder += b;
            }

            sb.append(remainder);

            n = (n - remainder) / base;
        }

        return sb.reverse().toString();
    }
    private static final String[] MORSE_DIGITS = {
            "11111", // 0  (-----)
            "01111", // 1  (.----)
            "00111", // 2  (..---)
            "00011", // 3  (...--)
            "00001", // 4  (....-)
            "00000", // 5  (.....)
            "10000", // 6  (-....)
            "11000", // 7  (--...)
            "11100", // 8  (---..)
            "11110"  // 9  (----.)
    };

    public static String toMorseCode(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Must be non-negative");
        }

        String s = Integer.toString(n);
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
//            if (i > 0) result.append(" "); // separator
            result.append(MORSE_DIGITS[s.charAt(i) - '0']);
        }

        return result.toString();
    }

    static void main() {
//        String s = "1";
//        int i = 0;
//        int base = -3;
//        while (i<30) {
//            StringBuilder n = new StringBuilder();
//            char curr = s.charAt(0);
//            int ct = 0;
//            for  (char c:s.toCharArray()) {
//                if (c==curr) {
//                    ct++;
//                    if (ct>3) {
//                        System.out.println("YES");
//                    }
//                } else {
//                    n.append(toNegativeBase(ct,base));
//                    n.append(toNegativeBase(Integer.parseInt(String.valueOf(curr)),base));
//                    ct = 1;
//                    curr = c;
//                }
//            }
//            n.append(toNegativeBase(ct,base));
//            n.append(toNegativeBase(Integer.parseInt(String.valueOf(curr)),base));
//
//            s = n.toString();
//            System.out.println(s);
//            i++;
//        }
        String s = "1";
        int i = 0;
        int base = -3;
        while (i<100) {
            StringBuilder n = new StringBuilder();
            char curr = s.charAt(0);
            int ct = 0;
            int ans = 0;
            for  (char c:s.toCharArray()) {
                if (c==curr) {
                    ct++;
                    ans = Math.max(ans,ct);
                } else {
                    n.append(toMorseCode(ct));
                    n.append(curr);
                    ct = 1;
                    curr = c;
                }
            }
            n.append(toMorseCode(ct));
            n.append(curr);
            System.out.println();
            System.out.println();

            System.out.println((double)n.length()/s.length());

            s = n.toString();
//            System.out.println(s);
            i++;
        }
    }
}
