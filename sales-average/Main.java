import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        int[] sales = new int[n];
        long sum = 0;

        for (int i = 0; i < n; i++) {
            sales[i] = sc.nextInt();
            sum += sales[i];
        }

        double avg = (double) sum / n;
        int count = 0;
        long aboveAvgSum = 0;

        for (int i = 0; i < n; i++) {
            if (sales[i] > avg) {
                count++;
                aboveAvgSum += sales[i];
            }
        }

        System.out.printf("%.2f %d %d\n", avg, count, aboveAvgSum);
        sc.close();
    }
}
