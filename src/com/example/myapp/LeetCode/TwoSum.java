package com.example.myapp.LeetCode;

public class TwoSum {
public static void main(String[] args) {
	int[] number= {2,5,4,6,8,1,6,3};
	System.out.println("this code show 9 is sum two number of array that numbers");
	int target=9;
	for(int i=0;i<number.length;i++) {
		for (int j=i+1;j<number.length;j++) {
		    int	result=number[i]+number[j];
			if(result==target) {
				System.out.println("number["+i+"]+number["+j+"] = "+number[i]+"+"+number[j]+" sum="+target);
			}
		}
	}
}
}
