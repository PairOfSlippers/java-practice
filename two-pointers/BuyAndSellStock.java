// LeetCode #121 - Best Time to Buy and Sell Stock
// Time : O(n) || Space : O(1)

import java.util.Scanner;

public class BuyAndSellStock {
    public static int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;
        for (int i = 0; i < prices.length; i++) {
            if (prices[i] < minPrice)
                minPrice = prices[i];
            else {
                int d = prices[i] - minPrice;
                if (maxProfit < d)
                    maxProfit = d;
            }
        }
        return maxProfit;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter number of prices: ");
        int n = in.nextInt();
        int[] prices = new int[n];
        System.out.println("Enter prices: ");
        for (int i = 0; i < n; i++)
            prices[i] = in.nextInt();
        System.out.println("Maximum profit is: " + maxProfit(prices));
    }
}