package day_25_dec_2026;
public class StockProfit {
    public static void main(String[] args) {
        int[] arr = {70, 15, 50, 30, 65, 40};

        int minPrice = arr[0];
        int maxProfit = 0;
        int buyPrice = 0;
        int sellPrice = 0;

        for (int i = 1; i < arr.length; i++) {

            int profit = arr[i] - minPrice;

            if (profit > maxProfit) {
                maxProfit = profit;
                buyPrice = minPrice;
                sellPrice = arr[i];
            }

            if (arr[i] < minPrice) {
                minPrice = arr[i];
            }
        }

        System.out.println("Best Trade Profit: Rs " + maxProfit
                + " (Buy @ Rs " + buyPrice
                + ", Sell @ Rs " + sellPrice + ")");
    }
}
