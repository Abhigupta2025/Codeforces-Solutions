import java.io.*;
 
public class Main {
    public static void main(String[] z) throws Exception {
        BufferedReader r = new BufferedReader(new InputStreamReader(System.in));
        String l = r.readLine();
        if (l == null) return;
        int t = Integer.parseInt(l.trim());
        StringBuilder b = new StringBuilder();
        while (t-- > 0) {
            String s = r.readLine().trim();
            boolean o = s.charAt(0) == 'a' || s.charAt(1) == 'b' || s.charAt(2) == 'c';
            b.append(o ? "YES
" : "NO
");
        }
        System.out.print(b);
    }
}