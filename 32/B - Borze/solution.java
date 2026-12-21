import java.io.*;
 
public class Main {
    public static void main(String[] z) throws Exception {
        BufferedReader r = new BufferedReader(new InputStreamReader(System.in));
        String s = r.readLine();
        if (s == null) return;
        s = s.trim();
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '.') {
                b.append('0');
            } else {
                i++;
                b.append(s.charAt(i) == '.' ? '1' : '2');
            }
        }
        System.out.println(b);
    }
}