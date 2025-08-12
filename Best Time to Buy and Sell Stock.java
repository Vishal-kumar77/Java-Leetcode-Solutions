// Problem :You are given an array prices where prices[i] is the price of a given stock on the ith day.

// You want to maximize your profit by choosing a single day to buy one stock and choosing a different day in the future to sell that stock.

class Solution {
    public int maxProfit(int[] prices) {
        int max_profit=0;
        int buy_min=prices[0];
        for(int i=1;i<prices.length;i++){
           int sell=prices[i];
           int temp_profit=sell-buy_min;
           max_profit=Math.max(max_profit,temp_profit);
           buy_min=Math.min(buy_min,sell);
        }
        return max_profit;
    }
}