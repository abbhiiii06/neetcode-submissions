class Solution {
    public int maxProfit(int[] prices) {
        int buy=prices[0];
        int maxprofit=0;
        for(int i=0;i<prices.length;i++){
            if(prices[i]<buy){
                buy=prices[i];
            }
            int currentprofit=prices[i]-buy;
            if(currentprofit>maxprofit){
                maxprofit=currentprofit;
            }
        }
        return maxprofit;
    }
}
