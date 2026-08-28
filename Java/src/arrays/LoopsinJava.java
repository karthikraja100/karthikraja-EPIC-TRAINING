package arrays;

public class LoopsinJava {
public static void main(String[] args) {
	//example using for
	//for(int i=0;i<=5;i++) {
		//System.out.println(i);	
		//}
	//example using while 
	//declaration
	//while(condition)
	//step
	//System.out.println();
	//int i=5;
	//while(i>=0) {//4>=5-false
		//System.out.print(i+" ");
		//i--;
	/*}
	System.out.println();
	do {
		System.out.println(i);
	}while(i>10);*/
	
	 int[] arr = {2, 3, 1, 2, 4, 3};
	 
//	 for(int index=0;index<=arr.length-1;index++) {
//		 System.out.println(arr[index]);
//	 }
	 System.out.println("using for each");
	 for(int i : arr) {
		 System.out.println(i);
	 }
}
}
