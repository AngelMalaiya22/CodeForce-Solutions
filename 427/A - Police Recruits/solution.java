import java.util.Scanner;
 
public class PoliceRecruits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 
        int n = sc.nextInt();
        int officers = 0;
        int untreated = 0;
 
        for (int i = 0; i < n; i++) {
            int event = sc.nextInt();
 
            if (event == -1) {
                if (officers > 0) {
                    officers--; // An available officer investigates the crime
                } else {
                    untreated++; // No free officers, crime goes untreated
                }
            } else {
                officers += event; // Recruit new officers
            }
        }
 
        System.out.println(untreated);
        sc.close();
    }
}