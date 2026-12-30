class Solution {
    public int maxProfit(int[] prices) {
        int minPrice = prices[0];
        int maxPrice = 0;
        for(int i=0;i<prices.length;i++){
            minPrice = Math.min(minPrice,prices[i]);
            int price = prices[i]-minPrice;
            maxPrice = Math.max(price,maxPrice);
        }
        return maxPrice;
    }
}