import java.io.*;

public class RelationalOperatorExample {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int a = Integer.parseInt(br.readLine().trim());
        int b = Integer.parseInt(br.readLine().trim());
        System.out.println(a > b ? "true" : "false");
    }
}
