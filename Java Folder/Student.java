import java.util.*;
public  class Student{
String name;
String collegename;
String branchname;
int rollnumber;
float cgpa ;
public Student(){
this.collegename="Amrita college";
this.branchname="cse";
}
public static void main(String[]arg){
Student s1=new Student();
s1.name="ram";
System.out .println(s1.name);
s1.rollnumber=1234;
System.out .println(s1.rollnumber);
s1.cgpa=9.6f;
System.out .println(s1.cgpa);


Scanner sc=new Scanner(System.in);
Student s2=new Student();
System.out.println("enter the name  of student s2:");
s2. name=sc.nextLine();
System.out.println(s2.name);
System.out.println("enter the roll number:");
s2.rollnumber=sc.nextInt();
System.out.println( s2.rollnumber);
System.out.println("enter the cgpa:");
s2.cgpa=sc.nextFloat();
System.out.println(s2.cgpa);

}
}




