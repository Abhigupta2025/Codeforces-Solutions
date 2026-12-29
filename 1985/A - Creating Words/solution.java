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
            String a = k.nextToken();
            String b = k.nextToken();
            s.append(b.charAt(0)).append(a.substring(1)).append(' ')
             .append(a.charAt(0)).append(b.substring(1)).append('
');
        }
        System.out.print(s);
    }
}