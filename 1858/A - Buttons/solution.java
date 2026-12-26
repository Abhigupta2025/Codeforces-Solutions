import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] z) throws Exception {
        BufferedReader r = new BufferedReader(new InputStreamReader(System.in));
        String l = r.readLine();
        if (l == null) return;
        int t = Integer.parseInt(l.trim());
        StringBuilder s = new StringBuilder();
        while (t-- > 0) {
            StringTokenizer k = new StringTokenizer(r.readLine());
            int a = Integer.parseInt(k.nextToken());
            int b = Integer.parseInt(k.nextToken());
            int c = Integer.parseInt(k.nextToken());
            s.append(a + (c % 2) > b ? "First
" : "Second
");
        }
        System.out.print(s);
    }
}