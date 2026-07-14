import java.util.*;

public class TestAddingLSUpdated {
    static int mod = 2;
    static int splitTest =30;
    static class Num {
        public int value;

        public Num(int value) {
            this.value = value;
        }
        public String toString() {
            return "{" + value + "}" ;
        }
    }
//    public static ArrayList<Integer> findSplits(String s) {
//        ArrayList<Integer> splits = new ArrayList<>();
//        for (int i = 0; i<s.length()-1; i++) {
//            if (checkSplit(s,i)) {
//                splits.add(i);
//            }
//        }
//        return splits;
//    }
//    public static boolean checkSplit(String s, int idx) { //split's after that idx
//        String left = s.substring(0,idx+1);
//        String right = s.substring(idx+1,s.length());
//        String whole = s;
//        for (int gen = 0; gen < splitTest; gen++) {
//            left = runOnce(left);
//            right = runOnce(right);
//            whole = runOnce(whole);
//
//            if (!(left + right).equals(whole))
//                return false;
//        }
//        return true;
//    }
    public static ArrayList<Num> runOnce(ArrayList<Num> s) {
        ArrayList<Num> newS = new ArrayList<>();
        int curr = s.get(0).value;
        int ct = 0;
        for  (Num x:s) {
            if (x.value==curr) {
                ct+=curr;
            } else {
                newS.add(new Num(ct%mod));
                newS.add(new Num(curr));
                curr = x.value;
                ct = curr;
            }
        }
        newS.add(new Num(ct%mod));
        newS.add(new Num(curr));

        return newS;
    }
    private static final Random RANDOM = new Random();

    public static ArrayList<Num> randomDigitString(int length) {
        ArrayList<Num> sb = new ArrayList<>();

        for (int i = 0; i < length; i++) {
            sb.add(new Num(RANDOM.nextInt(mod))); // 0-mod
        }

        return sb;
    }
    public static boolean hasRunGreaterThan(int length,String s) {
        char curr = s.charAt(0);
        int ct = 0;
        for (char c : s.toCharArray()) {
            if (c == curr) {
                ct++;
                if (ct > length) {
                    return true;
                }
            } else {
                ct = 1;
                curr = c;
            }

        }
        return false;
    }
    public static void runMultiple(ArrayList<Num> seed,int ct) {
        ArrayList<Num> s1 =seed;

        for (int i = 0; i<ct; i++) {
            ArrayList<Num> newS = runOnce(s1);
            System.out.println(s1);
            s1 = newS;
        }
    }
    public static void findGrowthRate(int m) {
        mod = m;
        ArrayList<Num> s = randomDigitString(10);

        int i = 0;

        while (i<50) {
            ArrayList<Num> n = runOnce(s);
            if (i==49) {
                System.out.println((double)n.size()/s.size());
            }
            s= n;
            i++;
        }
    }


    static void main() {
//        ArrayList<Num> seed = new ArrayList<>(List.of(new Num(10)));
//        runMultiple(seed,10);

//        findGrowthRate(24);

            HashMap<Double,ArrayList<Integer>> rates = new HashMap<>();

            for (int j = 0; j<98; j++) {
                ArrayList<Num> s = randomDigitString(10);

                int i = 0;

                while (i<60) {
                    System.out.println(i);
                    ArrayList<Num> n = runOnce(s);
                    if (i==59) {
                        double growthRate = (double)n.size()/s.size();
                        if (!rates.containsKey(Math.round(growthRate * 10.0) / 10.0)) {
                            rates.put(Math.round(growthRate * 10.0) / 10.0, new ArrayList<>());
                        }
                        rates.get(Math.round(growthRate * 10.0) / 10.0).add(mod);

                        mod++;
                    }

                    s= n;
                    i++;
                }

            }
            System.out.println(rates);
        System.out.println(rates.get(1.0).size());
        System.out.println(rates.get(1.1).size());
        System.out.println(rates.get(1.2).size());
    }

}


