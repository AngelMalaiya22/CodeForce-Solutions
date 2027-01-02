import java.util.Scanner;
 
public class Doming {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
 
        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();
 
            char first = s.charAt(0);
            int count = 0;
 
            for (int i = 0; i < n; i++) {
                if (s.charAt(i) == first) {
                    count++;
                } else {
                    break;
                }
            }
 
            System.out.println(count);
        }
 
        sc.close();
    }
}