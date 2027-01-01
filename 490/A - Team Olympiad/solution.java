import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] z) throws Exception {
        BufferedReader r = new BufferedReader(new InputStreamReader(System.in));
        String l = r.readLine();
        if (l == null) return;
        int n = Integer.parseInt(l.trim());
        StringTokenizer k = new StringTokenizer(r.readLine());
        int[] a = new int[n];
        int[] b = new int[n];
        int[] c = new int[n];
        int p = 0, q = 0, m = 0;
        for (int i = 1; i <= n; i++) {
            int t = Integer.parseInt(k.nextToken());
            if (t == 1) a[p++] = i;
            else if (t == 2) b[q++] = i;
            else c[m++] = i;
        }
        int w = Math.min(p, Math.min(q, m));
        StringBuilder s = new StringBuilder();
        s.append(w).append('
');
        for (int i = 0; i < w; i++) {
            s.append(a[i]).append(' ').append(b[i]).append(' ').append(c[i]).append('
');
        }
        System.out.print(s);
    }
}