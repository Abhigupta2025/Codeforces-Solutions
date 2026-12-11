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
            int sum = 0;
            for (int i = 0; i < n; i++) {
                sum += Integer.parseInt(s.nextToken());
            }
            b.append(sum % 2 == 0 ? "YES
" : "NO
");
        }
        System.out.print(b);
    }
}