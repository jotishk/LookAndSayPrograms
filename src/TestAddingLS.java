import java.util.*;

public class TestAddingLS {
    static int mod = 3;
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
        char curr = s.charAt(0);
        long ct = 0;
        for  (char c:s.toCharArray()) {
            if (c==curr) {
                ct+=Integer.parseInt(String.valueOf(curr));
            } else {
                n.append(ct%mod);
                n.append(curr);

                curr = c;
                ct = Integer.parseInt(String.valueOf(curr));
            }
        }

        n.append(ct%mod);
        n.append(curr);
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
    public static HashSet<String> filterElements(Set<String> elements) {
        // filters if it is pointing to an element
        HashSet<String> trueElements = new HashSet<>();

        for (String s:elements) {
            if (s.contains(runOnce(s))) {
                trueElements.add(s);
            }
        }
        HashSet<String> pointingTo = new HashSet<>();

        // filters if it is being pointed to
        for (String keys:elements) {

            if (elements.contains(runOnce(keys))) {
                trueElements.add(keys);
            }
        }
        for (String keys: trueElements) {{
            pointingTo.add(runOnce(keys));
        }}
        HashSet<String> newTrueElements = new HashSet<>();
        for (String key: trueElements) {
            if (pointingTo.contains(key)) {
                newTrueElements.add(key);
            }
        }
        return newTrueElements;
    }
    public static void runMultiple(String seed,int ct) {
        String s1 =seed;

        for (int i = 0; i<ct; i++) {
            String newS = runOnce(s1);
            System.out.println(s1 + " " + s1.length());
            s1 = newS;
        }
    }
    static void main() {
//        for (int j = 0; j<20; j++) {
//            String s = randomDigitString(10);
//
//            int i = 0;
//
//            while (i<100) {
//                StringBuilder n = new StringBuilder();
//                char curr = s.charAt(0);
//                int ct = 0;
//                for  (char c:s.toCharArray()) {
//                    if (c==curr) {
//                        ct+=Integer.parseInt(String.valueOf(curr));
//                    } else {
//                        n.append(ct%mod);
//                        n.append(curr);
//                        curr = c;
//                        ct = Integer.parseInt(String.valueOf(curr));
//                    }
//                }
//
//                n.append(ct%mod);
//                n.append(curr);
//                System.out.println((double)n.length()/s.length());
//
//                s = n.toString();
////            System.out.println(s);
//                i++;
//            }
//            System.out.println();
//        }


//        System.out.println(findSplits("4422334421121142341122242213214433313334421334222122242244223344211211423411222422132144333133344213342221222422"));
//        runMultiple("1",20);


//        HashMap<String,Integer> elements = new HashMap<>();
//        int i = 0;
//        while (i<10){
//            System.out.println(i);
////            String s2 = "00110012210011";
//            String s2 = randomDigitString(20);
//            ArrayList<String> tests = new ArrayList<>();
//            for (int x = 0; x<20; x++) {
//                tests.add(s2);
//                s2 = runOnce(s2);
//            }
//            for (String s:tests) {
//                ArrayList<Integer> splits = findSplits(s);
//                for (int j = 0; j<splits.size(); j++) {
//                    if (j==0) {
//                        elements.put(s.substring(0,splits.get(j)+1),elements.getOrDefault(s.substring(0,splits.get(j)+1),0)+1);
//                    } else {
//                        elements.put(s.substring(splits.get(j-1)+1,splits.get(j)+1),elements.getOrDefault(s.substring(splits.get(j-1)+1,splits.get(j)+1),0)+1);
//                    }
//                }
//                if (splits.size()>0) {
//                    elements.put(s.substring(splits.getLast()+1),elements.getOrDefault(s.substring(splits.getLast()+1),0)+1);
//                } else {
//                    elements.put(s,elements.getOrDefault(s,0)+1);
//                }
//            }
//
//
//            i++;
//        }
//        System.out.println(elements.keySet());
//        HashSet<String> trueElements = filterElements(elements.keySet());
//        System.out.println(trueElements);
//        System.out.println(trueElements.size());
//        HashSet<String> trueElements2 = filterElements(trueElements);
//        System.out.println(trueElements2);
//        System.out.println(trueElements2.size());
//        HashSet<String> trueElements3 = filterElements(trueElements2);
//        System.out.println(trueElements3);
//        System.out.println(trueElements3.size());






//        for (String e : elements) {
//            if (!findSplits(e).isEmpty()) {
//                System.out.println("Not irreducible: " + e);
//            }
//        }
//        System.out.println(findSplits("0011"));
//        String test= "11";
//        for (int i = 0; i<20; i++) {
//            System.out.println(test);
//            test = runOnce(test);
//        }
//        int i = 0;
//        while (i<30){
//            String s = randomDigitString(10);
//            int j = 0;
//            while (j<40) {
//                String newS = runOnce(s);
//                System.out.println((double)newS.length()/s.length());
//                s = newS;
//                j++;
//            }
//            System.out.println();
//            i++;
//        }

//        int i = 0;
//        while (i < 30) {
//            String s = randomDigitString(10);
//            String org = s;
//            int j = 0;
//            while (j < 40) {
//                String newS = runOnce(s);
//                if (hasRunGreaterThan(3,newS)) {
//                    System.out.println(org + " " + newS + " " + j);
//                }
//                s=  newS;
//                j++;
//
//            }
//            i++;
//        }
    }
}

