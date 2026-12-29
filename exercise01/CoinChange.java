package exercise01;

public class CoinChange {

    public static void main(String[] args) {

        int amount = 87;
        int[] coins = {25, 10, 5, 1};

        int count = 0;

        for (int i = 0; i < coins.length; i++) {

            int number = amount / coins[i];

            amount = amount % coins[i];

            count = count + number;

            System.out.println(coins[i] + " : " + number);
        }

        System.out.println("Total coins: " + count);
    }
}