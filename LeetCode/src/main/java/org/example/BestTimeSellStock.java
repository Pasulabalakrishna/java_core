package org.example;

public class BestTimeSellStock {
    public static void main(String[] args) {
        int prices[] = {7, 5, 3, 1};
        int max = maxProfit(prices);
        System.out.println(max);
    }

    public static int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE; // track lowest price
        int maxProfit = 0;

        for (int price : prices) {
            if (price < minPrice) { // rotate un till you find min if next value is big it will go else condition
                minPrice = price;
            } else {
                maxProfit = Math.max(maxProfit, price - minPrice);
            }
        }

        return maxProfit;
    }


}
