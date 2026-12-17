import java.util.*;

class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int rsum = n * (n + 1) / 2;

        int asum = 0;

        for (int i = 0; i < n - 1; i++) {
            int num = sc.nextInt();

            asum = asum + num;
        }

        int mval = 0;

        mval = rsum - asum;

        System.out.println(mval + "");
    }
}
