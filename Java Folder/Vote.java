import java.util.*;
public class Vote{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.println("enter the value of a:");
int a=sc.nextInt();
int k=++a;
if(k>18){
System.out.println("yes the student is eligiable for the voting");
}
else{
System.out.println("no the student is not eligible for the voting");
}
}
}
