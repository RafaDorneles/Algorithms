package Easy;

public class BestTimetoBuyandSellStock {

    public int maxProfit(int[] prices) {

        int minProfit = prices[0];
        int maxProfitVarible = 0;

        for (int i = 1; i < prices.length; i++) {

            int profit = prices[i] - minProfit;

            if (profit > maxProfitVarible) {

                maxProfitVarible = profit;

            }

            if (prices[i] < minProfit) {

                minProfit = prices[i];

            }

        }

        return maxProfitVarible;
    }

}