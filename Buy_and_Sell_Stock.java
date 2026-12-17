class Solution {
    public int maxProfit(int[] prices) {
        int profit;
        int current;
        int min = prices[0];
        int max_profit = 0;
        for (int i = 0;i<prices.length;i++){
            current = prices[i];

         profit = current - min;
            
             
             if(profit>max_profit){
                max_profit = profit; 
             }
             if(min>current){
                min=current;
             }

        
             


        }
         return max_profit;

    }   
    
}