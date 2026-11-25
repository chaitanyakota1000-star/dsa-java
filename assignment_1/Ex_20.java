package assignment_1;

public class Ex_20 {

    public static void main(String[] args) {

        int weights[] = { 1, 3, 4, 5 };
        int values[] = { 10, 40, 50, 70 };

        int N = weights.length;
        int C = 8;

        int dp[][] = new int[N + 1][C + 1];

        for (int i = 1; i <= N; i++) {

            for (int w = 1; w <= C; w++) {

                if (weights[i - 1] <= w) {

                    int take = values[i - 1] +
                            dp[i - 1][w - weights[i - 1]];

                    int skip = dp[i - 1][w];

                    dp[i][w] = Math.max(take, skip);

                } else {

                    dp[i][w] = dp[i - 1][w];
                }
            }
        }

        System.out.println(dp[N][C]);
    }
}