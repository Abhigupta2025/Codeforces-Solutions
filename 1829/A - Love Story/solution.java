import java.io.*;
 
public class Main {
    public static void main(String[] z) throws Exception {
        BufferedReader r = new BufferedReader(new InputStreamReader(System.in));
        String l = r.readLine();
        if (l == null) return;
        int t = Integer.parseInt(l.trim());
        String p = "codeforces";
        StringBuilder b = new StringBuilder();
        while (t-- > 0) {
            String s = r.readLine().trim();
            int c = 0;
            for (int i = 0; i < 10; i++) {
                if (s.charAt(i) != p.charAt(i)) c++;
            }
            b.append(c).append('
');
        }
        System.out.print(b);
    }
}