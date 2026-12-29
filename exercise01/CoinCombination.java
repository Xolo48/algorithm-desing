package exercise01;

public class CoinCombination {

    public static void main(String[] args) {

        int[] coins = {1, 2, 5};
        int amount = 5;

        int[] dp = new int[amount + 1];

        for (int i = 1; i <= amount; i++) {

            dp[i] = amount + 1;

            for (int j = 0; j < coins.length; j++) {

                if (coins[j] <= i) {

                    dp[i] = Math.min(dp[i],
                                    dp[i - coins[j]] + 1);
                }
            }
        }

        System.out.println("Minimum coins: " + dp[amount]);
    }
}