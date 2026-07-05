import java.util.*;
public class number1{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.println("enter the value of a:");
int a=sc.nextInt();
if(a>95){
System.out.println("the student has got the o grade ");
}
if(a>90 and a<95){
System.out.println("the student has got the A+ grade");
}
if(a>85 and a<90){
System.out.println("the student has go the A grade");
}
if(a>80 and a<85){
System.out.println("the student has go the B+ grade");
}
if(a>75 and a<80){
System.out.println("the student has go the B grade");
}
if(a>70 and a<75){
System.out.println("the student has go the c grade");
}
if(a>50 and a<70){
System.out.println("the student has go the p grade");
}
if(a<50){
System.out.println("the student has go the F grade");
}
}
}

