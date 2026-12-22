import java.util.Scanner;

public class Amusing_Joke {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String guest = sc.next();
        String host = sc.next();
        String pile = sc.next();

        // Check length first
        if (guest.length() + host.length() != pile.length()) {
            System.out.println("NO");
            return;
        }

        // Count frequency of each uppercase letter A-Z
        int[] freq = new int[26];

        for (char c : guest.toCharArray()) {
            freq[c - 'A']++;
        }
        for (char c : host.toCharArray()) {
            freq[c - 'A']++;
        }
        for (char c : pile.toCharArray()) {
            freq[c - 'A']--;
        }

        // If every count is 0, both sides have the exact same letters
        for (int count : freq) {
            if (count != 0) {
                System.out.println("NO");
                return;
            }
        }

        System.out.println("YES");
        sc.close();
    }
}