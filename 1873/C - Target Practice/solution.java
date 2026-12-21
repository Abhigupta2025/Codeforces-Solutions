import java.io.*;
 
public class Main {
    public static void main(String[] z) throws Exception {
        BufferedReader r = new BufferedReader(new InputStreamReader(System.in));
        String x = r.readLine();
        if (x == null) return;
        int t = Integer.parseInt(x.trim());
        StringBuilder b = new StringBuilder();
        while (t-- > 0) {
            int p = 0;
            for (int i = 0; i < 10; i++) {
                String s = r.readLine().trim();
                for (int j = 0; j < 10; j++) {
                    if (s.charAt(j) == 'X') {
                        p += 1 + Math.min(Math.min(i, j), Math.min(9 - i, 9 - j));
                    }
                }
            }
            b.append(p).append('
');
        }
        System.out.print(b);
    }
}