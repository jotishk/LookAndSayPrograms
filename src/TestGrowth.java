public class TestGrowth {
    static void main() {
        String s = "1";
        int i = 0;
        int sum = 1;

        while (i<30) {
            StringBuilder n = new StringBuilder();
            char curr = s.charAt(0);
            int ct = 0;
            for  (char c:s.toCharArray()) {
                if (c==curr) {
                    ct+=Integer.parseInt(String.valueOf(curr));
                } else {
                    n.append(ct);
                    n.append(curr);
                    ct = 1;
                    curr = c;
                }
            }

            n.append(ct);
            n.append(curr);
            s = n.toString();


//            System.out.println(n);
            i++;
        }
    }
}
