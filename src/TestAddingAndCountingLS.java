import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Random;

public class TestAddingAndCountingLS {
    static int mod = 9;
    static int splitTest =30;
    public static ArrayList<Integer> findSplits(String s) {
        ArrayList<Integer> splits = new ArrayList<>();
        for (int i = 0; i<s.length()-1; i++) {
            if (checkSplit(s,i)) {
                splits.add(i);
            }
        }
        return splits;
    }
    public static boolean checkSplit(String s, int idx) { //split's after that idx
        String left = s.substring(0,idx+1);
        String right = s.substring(idx+1,s.length());
        String whole = s;
        for (int gen = 0; gen < splitTest; gen++) {
            left = runOnce(left);
            right = runOnce(right);
            whole = runOnce(whole);

            if (!(left + right).equals(whole))
                return false;
        }
        return true;
    }
    public static String runOnce(String s) {
        StringBuilder n = new StringBuilder();

        long[] ct = new long[10];
        for  (char c:s.toCharArray()) {
            ct[Integer.parseInt(String.valueOf(c))] += Integer.parseInt(String.valueOf(c));
        }
        for (int i = 0; i<=9; i++) {
            if (ct[i]>0) {
                n.append(ct[i]%mod); // add mod here
                n.append(i);
            }

        }

        s = n.toString();

        return s;
    }
    private static final Random RANDOM = new Random();

    public static String randomDigitString(int length) {
        StringBuilder sb = new StringBuilder(length);

        for (int i = 0; i < length; i++) {
            sb.append(RANDOM.nextInt(mod)); // 0-9
        }

        return sb.toString();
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
    public static void runMultiple(String seed,int ct) {
        String s1 =seed;

        for (int i = 0; i<ct; i++) {
            String newS = runOnce(s1);
            System.out.println(s1 + " " + s1.length());
            s1 = newS;
        }
    }
    public static void findMacroCandidateCycles() {
        int max2 = 0;
        HashMap<String,Integer> strings = new HashMap<>();
        for (int j = 0; j<1000; j++) {
            String s1 = randomDigitString(100);
            String flag = s1;
            int max = 0;

            for (int i = 0; i<100; i++) {
                String newS = runOnce(s1);
                if (i>2) {
                    max = Math.max(max,newS.length());
                }

                s1 = newS;
            }
            if (max<23) {
                strings.put(flag,max);
            }
            max2 = Math.max(max2,max);

        }

        System.out.println(strings);

    }
    public static void findMacroMaxLength() {
        int max2 = 0;
        HashMap<String,Integer> strings = new HashMap<>();
        for (int j = 0; j<50000; j++) {
            String s1 = randomDigitString(10);
            String flag = s1;
            int max = 0;

            for (int i = 0; i<200; i++) {
                String newS = runOnce(s1);
                if (i>60) {
                    if (max ==24) {
                        System.out.println(flag);
                    }
                    max = Math.max(max,newS.length());
                }

                s1 = newS;
            }
            if (max<23) {
                strings.put(flag,max);
            }
            max2 = Math.max(max2,max);

        }

        System.out.println(max2);
    }
    public static int findCycleLength(String seed) {
        String s1 =seed;
        HashMap<String,Integer> strings = new HashMap<>();

        for (int i = 0; i<200; i++) {
            String newS = runOnce(s1);
            if (strings.containsKey(s1)) {
                return i - strings.get(s1);
            } else {
                strings.put(s1,i);
            }
            s1 = newS;
        }

        return -1;
    }
    public static void findMacroCycleLength() {

        HashMap<Integer,Integer> lengths = new HashMap<>();

        for (int j = 0; j<500000; j++) {
            String s1 = randomDigitString(10);
            String flag = s1;
            HashMap<String,Integer> strings = new HashMap<>();
            boolean flag2  =false;
            for (int i = 0; i < 500; i++) {
                String newS = runOnce(s1);
                if (strings.containsKey(s1)) {
                    int length = i-strings.get(s1);
                    if (length==1) {
                        System.out.println(flag);
                    }
                    lengths.put(length,lengths.getOrDefault(length,0)+1);
                    flag2 = true;
                    break;
                } else {
                    strings.put(s1, i);
                }
                s1 = newS;
            }
            if (flag2) {
                continue;
            }
            lengths.put(-1,lengths.getOrDefault(-1,0)+1);

        }
        System.out.println(lengths);
    }
    public static void findMaxLength(String seed) {


        String s1 = seed;

        int max = 0;

        for (int i = 0; i<100; i++) {
            String newS = runOnce(s1);
            if (i>2) {
                max = Math.max(max,newS.length());
            }

            s1 = newS;
        }

        System.out.println(max);
    }

    static HashMap<String, Long> components;
    static long currComp = 1;
    static void generateComponent(String seed) {
        String s1 =seed;
        if (components.containsKey(seed)) {
            return;
        }
        for (int i = 0; i<200; i++) {
            String newS = runOnce(s1);
            components.put(s1,currComp);
            if (newS.equals(seed)) {
                break;
            }
            s1 = newS;
        }
        currComp++;
    }
    static void findComponents(String seed) {
        String s1 =seed;
        HashMap<String,Integer> strings = new HashMap<>();

        for (int i = 0; i<200; i++) {
            String newS = runOnce(s1);
            if (strings.containsKey(s1)) {
                generateComponent(s1);
            } else {
                strings.put(s1,i);
            }
            s1 = newS;
        }

    }
    static HashMap<Integer,Integer> cycleLengths;
    static int count;
    static String transform(int[] freq) {
        StringBuilder sb = new StringBuilder();

        for (int d = 1; d <= mod-1; d++) {
            if (freq[d] > 0) {
                sb.append((d * freq[d])%mod);// add mod here
                sb.append(d);
            }
        }

        return sb.toString();
    }

    static void generate(int[] freq, int digit, int remaining) {
        if (digit == mod-1) {
            freq[mod-1] = remaining;

            String curr = transform(freq);
            int cycleLength = findCycleLength(curr);
            cycleLengths.put(cycleLength,cycleLengths.getOrDefault(cycleLength,0)+1);
            findComponents(curr);
            count++;


            if (count % 1000000 == 0) {
                System.out.println(count);
            }
            return;
        }

        for (int c = 0; c <= remaining; c++) {
            freq[digit] = c;
            generate(freq, digit + 1, remaining - c);
        }
    }
    static void main() {
        // REMEMBER TO CHANGE MOD
        runMultiple("1111",20);

        components = new HashMap<>();

        cycleLengths = new HashMap<>();
        for (int len = 1; len <= 20; len++) {
            generate(new int[mod], 0, len);
        }
        HashMap<Long,ArrayList<String>> graph = new HashMap<>();
        for (long i = 1; i<currComp ;i++) {
            graph.put(i,new ArrayList<>());
        }
        for (String key:components.keySet()) {
            graph.get(components.get(key)).add(key);
        }
        for (Long key:graph.keySet()) {
            if (graph.get(key).size()==1) {
                System.out.println(graph.get(key));
            }
        }
//        System.out.println(graph);

//        System.out.println(findCycleLength("99988877766655544332211"));
//        String s1 = randomDigitString(100);

//        runMultiple("51423312410518677168",100);
//        findMacroMaxLength();
//        findMaxLength("55555555555");

//        String s1 = randomDigitString(10);
//        System.out.println(s1+ " " + findCycleLength(s1));

//        findMacroCycleLength();

//        HashSet<String> curr = new HashSet<>();

//        String s1 =
//                "9896191543922139030011868844255299021810973019551038763461800899892270087165390554336693165783934314";
//        System.out.println(s1);
//        int max = 0;
//
//        for (int i = 0; i<100; i++) {
//            String newS = runOnce(s1);
//            if (i>10) {
//                max = Math.max(max,newS.length());
//            }
//            System.out.println(s1);
//            s1 = newS;
//        }

//        System.out.println(max);
//        HashSet<String> elements = new HashSet<>();
//        int i = 0;
//        while (i<100000){
//            String s = randomDigitString(10);
//            ArrayList<Integer> splits = findSplits(s);
//            for (int j = 0; j<splits.size(); j++) {
//                if (j==0) {
//                    elements.add(s.substring(0,splits.get(j)+1));
//                } else {
//                    elements.add(s.substring(splits.get(j-1)+1,splits.get(j)+1));
//                }
//            }
//            if (splits.size()>0) {
//                elements.add(s.substring(splits.getLast()+1));
//            } else {
//                elements.add(s);
//            }
//
//            i++;
//        }
//        System.out.println(elements);
//        System.out.println(elements.size());
    }
}

