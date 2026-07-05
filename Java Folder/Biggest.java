import java.util.*;
public class Biggest{
	public static void main(String[] args){
	Scanner sc=new Scanner(System.in);
	int count=1;
	int max=0;
	while(count<=3){
	System.out.println("enter the number:");
	int num=sc.nextInt();
	if(count==1){
	  max=num;
	}
	if(num>max){
	  max=num;
	}
	


	count++;
    }
    System.out.println("biigest number is:"+max);
}
}