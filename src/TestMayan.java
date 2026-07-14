import java.util.*;

public class TestMayan {

    static int splitTest =30;

    static class Mayan {
        public int dots;
        public int bars;

        public Mayan(int dots, int bars) {
            this.dots = dots;
            this.bars = bars;
        }
        public String toString() {
            return "{" + dots + " dots " + bars + " bars}" ;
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
    public static ArrayList<Mayan> runOnce(ArrayList<Mayan> s) {
       ArrayList<Mayan> newS = new ArrayList<>();
        Mayan curr = s.get(0);
        int ct = 0;
        for  (Mayan x:s) {
            if (curr.bars==0&&x.bars==0) {
                ct+=x.dots;
            } else if (curr.dots==x.dots && curr.bars == x.bars ){
                ct+=1;
            } else {
                if (curr.bars==0) {
                    int newBars = ct/5;
                    int newDots = ct%5;
                    newS.add(new Mayan(newDots,newBars));
                    newS.add(new Mayan(1,0));
                } else {
                    int newBars = ct/5;
                    int newDots = ct%5;
                    newS.add(new Mayan(newDots,newBars));
                    newS.add(new Mayan(curr.dots, curr.bars));
                }
                if (x.bars==0) {
                    ct=x.dots;
                } else {
                    ct=1;
                }
                curr = x;
            }
        }

        if (curr.bars==0) {
            int newBars = ct/5;
            int newDots = ct%5;
            newS.add(new Mayan(newDots,newBars));
            newS.add(new Mayan(1,0));
        } else {
            int newBars = ct/5;
            int newDots = ct%5;
            newS.add(new Mayan(newDots,newBars));
            newS.add(new Mayan(curr.dots, curr.bars));
        }


        return newS;
    }
    private static final Random RANDOM = new Random();

    public static ArrayList<Mayan> randomString(int length) {
        ArrayList<Mayan> s = new ArrayList<>();

        for (int i = 0; i < length; i++) {
            int num = RANDOM.nextInt(6)+1;
            s.add(new Mayan(num%5,num/5));
        }

        return s;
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
    public static int findBiggest(ArrayList<Mayan> s) {
        int max = 0;
        for (Mayan x:s) {
            max = Math.max(x.dots+x.bars*5,max);
        }
        return max;
    }
    public static int findLength(ArrayList<Mayan> s) {
        int ct = 0;
        for (Mayan x: s) {
            if (x.bars>0) {
                ct++;
            } else {
                ct += x.dots;
            }
        }
        return ct;
    }
    public static int[] findAbundance(ArrayList<Mayan> s) {
        int[] ct = new int[30];
        for (Mayan x: s) {
            if (x.bars>0) {
                ct[x.bars*5+x.dots] +=1;
            } else {
                ct[1] += x.dots;
            }
        }
        return ct;
    }
    public static double[] convertAbundance(int[] s) {
        int sum = 0;
        for (int x:s) {
            sum+=x;
        }
        double[] d = new double[30];
        for (int i = 0; i<30; i++) {
            d[i] = (double) s[i] /sum;
        }
        return d;
    }
    public static int[] findMaxRuns(ArrayList<Mayan> s) {
        int[] ans = new int[30];
        Mayan curr = s.get(0);
        int ct = 0;
        for  (Mayan x:s) {
            if (curr.bars==0&&x.bars==0) {
                ct+=x.dots;
            } else if (curr.dots==x.dots && curr.bars == x.bars ){
                ct+=1;
            } else {
                int value = curr.bars*5 + curr.dots;
                if (curr.bars==0) {
                    ans[1] = Math.max(ans[1],ct);
                } else {
                    ans[value] = Math.max(ans[value],ct);

                }
                if (x.bars==0) {
                    ct=x.dots;
                } else {
                    ct=1;
                }
                curr = x;
            }
        }

        int value = curr.bars*5 + curr.dots;
        if (curr.bars==0) {
            ans[1] = Math.max(ans[1],ct);
        } else {
            ans[value] = Math.max(ans[value],ct);

        }
        return ans;
    }
    static void main() {
//
//        for (int j = 0; j<30; j++) {
//            ArrayList<Mayan> seed = randomString(10);
//            System.out.println("SEED " + seed);
//            if (findBiggest(seed)>7) {
//                continue;
//            }
//            for (int i = 0; i<30; i++) {
//                ArrayList<Mayan> newS = runOnce(seed);
//                System.out.println(findBiggest(newS));
//                seed = newS;
//            }
//            System.out.println();
//        }

//        ArrayList<Mayan> s = new ArrayList<>();
//        s.add(new Mayan(1,0));
//
//
//
//
//
//        for (int i = 0; i<30; i++) {
//            ArrayList<Mayan> newS = runOnce(s);
//            System.out.println(newS + " " +findBiggest(newS));
//            s = newS;
//        }
        ArrayList<Mayan> seed = new ArrayList<>();
        seed.add(new Mayan(0,1));
        seed.add(new Mayan(0,1));
        seed.add(new Mayan(0,1));
        seed.add(new Mayan(0,1));
        seed.add(new Mayan(0,1));
        for (int i = 0; i<80; i++) {
            ArrayList<Mayan> newS = runOnce(seed);
            System.out.println(Arrays.toString(findMaxRuns(newS)));
//            System.out.println(Arrays.toString(convertAbundance(findAbundance(newS))));
            seed = newS;
        }
        // 73% dots
        // 13% 5
        // 11% 6
        // 1% 7
        // Growth looks to be approaching 1.14?
        // Max runs you can get of 5,6,7 are 2
    }
}


