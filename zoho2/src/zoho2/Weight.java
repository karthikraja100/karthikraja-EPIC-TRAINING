package zoho2;

import java.util.Arrays;

public class Weight {
	public static void main(String args[]) {
	int nums[]= {10, 36, 54, 89, 12};
	int pairs[][]=new int[nums.length][2];
	
	for(int i=0;i<nums.length;i++) {
		int w=0;
		int n=nums[i];
		
		for(int j=0;j<n;j++) {
			if(j*j==n){
			w+=5;
		}}
		
		if((n%4==0) && (n%6==0)) {
			w+=4;
		}
		
		if(n%2==0) {
			w+=3;
		}
		pairs[i][0]=n;
		pairs[i][1]=w;
	}
	Arrays.sort(pairs,(a,b)->a[1]-b[1]);
	
	for(int i=0;i<pairs.length;i++) {
		System.out.println("<"+pairs[i][0]+","+pairs[i][1]+">");
	}
}}
