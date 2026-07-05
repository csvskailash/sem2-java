import java.util.*;
public class ArayProcessor1{
	public static void main(String[]args){
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the size of the array:");
	int n=sc.nextInt();
	int[] arr=new int[n];


	System.out.println("enter "+ n +"elements");
	for (int i=0;i< n;i++){
	    arr[i]=sc.nextInt();
	}
	//function call
	display(arr);
}
public static void  display(int[] arr){
		System.out.println("Current array:");
                for (int i=0;i<arr.length;i++){
			System.out.println(arr[i]);
}
}
}


