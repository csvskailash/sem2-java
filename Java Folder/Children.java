import java.util.*;
public class Children{
int age;
String fathername;
String mothername;
int sibilings;
public Children(){


}
public static void main(String[] arg){
Scanner sc=new Scanner(System.in);
Children c1=new Children();
System.out.println("enter the age of the children:");
c1.age=sc.nextInt();
System.out.println(c1.age);
System.out.println("enter the name of the father:");
c1.fathername=sc.nextLine();
System.out.println(c1.fathername);
System.out.println("enter the name of the mother:");
c1.mothername=sc.nextLine();
System.out.println(c1.mothername);
System.out.println("enter the number of the sibilings:");
c1.sibilings=sc.nextInt();
System.out.println(c1.sibilings);
}
}





