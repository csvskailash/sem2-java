import java.util.*;
public class Teacher{
int teachers;
int dailyhours;
float salary;
String certificates;

public Teacher(){
this.teachers=6;
this.dailyhours=10;
this.salary=75000.00f;
this.certificates="phd";
}
public static void main(String[]arg){
Teacher t1=new Teacher();
Teacher t2=new Teacher();
System.out.println(t1.dailyhours);
System.out.println(t2.certificates);
}
}

