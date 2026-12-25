import java.io.*;
 
public class Main {
    public static void main(String[] z) throws Exception {
        BufferedReader r = new BufferedReader(new InputStreamReader(System.in));
        String x = r.readLine();
        if (x == null) return;
        int t = Integer.parseInt(x.trim());
        StringBuilder b = new StringBuilder();
        while (t-- > 0) {
            int n = Integer.parseInt(r.readLine().trim());
            String s = r.readLine().trim();
            int c = 0, e = 0;
            boolean f = false;
            for (int i = 0; i < n; i++) {
                if (s.charAt(i) == '.') {
                    c++;
                    e++;
                    if (c == 3) f = true;
                } else {
                    c = 0;
                }
            }
            b.append(f ? 2 : e).append('
');
        }
        System.out.print(b);
    }
}