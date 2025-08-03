package com.example.myapp.LeetCode;

public class BestTimeToBuyAndSellStock {
	public static void main(String[] args) {
		int[] prices= {7,2,4,6,5,3};
		int buyvalue=Integer.MAX_VALUE;//buy value to maximum value 
		int maxprofit=0;//maximum profit to minimum value
		int selldate=-1;
		int buydate=-1;// set date variables
		for(int i=0;i<prices.length;i++) {
			if(prices[i]<buyvalue) {
				buyvalue=prices[i];
				buydate=i+1;
			}else if(prices[i]-buyvalue>maxprofit) {
				maxprofit=prices[i]-buyvalue;
				 selldate=i+1;
			}
			
		}
		System.out.println("best time for buy"+buydate+"day price is"+buyvalue+ "\nbest time for sell "+selldate+"day price is = "
				+(maxprofit+buyvalue)+"\nprofit = "+maxprofit);
				
		
	}

}
