import java.util.Scanner;

public class LineTrip {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        for (int test = 0; test < t; test++) {
            int n = sc.nextInt();
            int x = sc.nextInt();

            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }

            // 1. Start at 0 and go to the first gas station
            int maxGap = a[0] - 0;

            // 2. Check the gap between every two gas stations
            for (int i = 1; i < n; i++) {
                int gap = a[i] - a[i - 1];
                if (gap > maxGap) {
                    maxGap = gap;
                }
            }

            // 3. Go from the last gas station to x and back to that station
            int lastGap = 2 * (x - a[n - 1]);
            if (lastGap > maxGap) {
                maxGap = lastGap;
            }

            System.out.println(maxGap);
        }

        sc.close();
    }
}