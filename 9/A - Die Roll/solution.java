import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] z) throws Exception {
        BufferedReader r = new BufferedReader(new InputStreamReader(System.in));
        String l = r.readLine();
        if (l == null) return;
        StringTokenizer k = new StringTokenizer(l);
        int y = Integer.parseInt(k.nextToken());
        int w = Integer.parseInt(k.nextToken());
        String[] p = {"", "1/6", "1/3", "1/2", "2/3", "5/6", "1/1"};
        System.out.println(p[7 - Math.max(y, w)]);
    }
}