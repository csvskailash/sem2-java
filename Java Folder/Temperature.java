import java.util.*;
public class Temperature{
public static void main(String [] args){
Scanner sc=new Scanner(System.in);
System.out.println("enter the value of the c:");
int c= sc.nextInt();
int f=(9/5)*c+32;
System.out.println(f);
}
}