import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] z) throws Exception {
        BufferedReader r = new BufferedReader(new InputStreamReader(System.in));
        String l = r.readLine();
        if (l == null) return;
        int t = Integer.parseInt(l.trim());
        StringBuilder b = new StringBuilder();
        while (t-- > 0) {
            int n = Integer.parseInt(r.readLine().trim());
            StringTokenizer s = new StringTokenizer(r.readLine());
            int c = 0, m = 0;
            for (int i = 0; i < n; i++) {
                if (Integer.parseInt(s.nextToken()) == 0) {
                    c++;
                    if (c > m) m = c;
                } else {
                    c = 0;
                }
            }
            b.append(m).append('
');
        }
        System.out.print(b);
    }
}