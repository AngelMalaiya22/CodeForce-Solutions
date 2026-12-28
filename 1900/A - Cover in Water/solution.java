import java.util.Scanner;
 
public class CoverInWater {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
 
        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();
 
            boolean hasThreeEmpty = false;
            int totalEmpty = 0;
 
            for (int i = 0; i < n; i++) {
                if (s.charAt(i) == '.') {
                    totalEmpty++;
                    if (i >= 2 && s.charAt(i - 1) == '.' && s.charAt(i - 2) == '.') {
                        hasThreeEmpty = true;
                    }
                }
            }
 
            if (hasThreeEmpty) {
                System.out.println(2);
            } else {
                System.out.println(totalEmpty);
            }
        }
 
        sc.close();
    }
}