import java.util.*;
public class Children1{
int age;
String fathername;
String mothername;
int sibilings;

public Children1() {

}// empty constructor

public Children1(int p1, String p2, String p3, int p4){
this.age = p1;
this.fathername = p2;
this.mothername = p3;
this.sibilings = p4;

}// parameterized constructor

public static void main(String[] arg){
Children1 c1 = new Children1(10,"F1","M1",2);
System.out.println(c1.age);
System.out.println(c1.fathername);
System.out.println(c1.mothername);
System.out.println(c1.sibilings);

Children1 c2 = new Children1(20,"F2","M2",4);
System.out.println(c2.age);
System.out.println(c2.fathername);
System.out.println(c2.mothername);
System.out.println(c2.sibilings);

}
}





