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
            StringTokenizer s = new StringTokenizer(r.readLine());
            int n = Integer.parseInt(s.nextToken());
            int k = Integer.parseInt(s.nextToken());
            s = new StringTokenizer(r.readLine());
            int p = 0;
            boolean ok = true;
            for (int i = 0; i < n; i++) {
                int x = Integer.parseInt(s.nextToken());
                if (x < p) ok = false;
                p = x;
            }
            b.append(k > 1 || ok ? "YES
" : "NO
");
        }
        System.out.print(b);
    }
}