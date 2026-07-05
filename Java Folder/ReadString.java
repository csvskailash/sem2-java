import java.util.Scanner;
public class ReadString{
	public static void main(String[] args){
	Scanner Scanner=new Scanner(System.in);
	System.out.print("enter the value of the full name:");
	String name=Scanner.nextLine();
	System.out.println("hello,"+name+"!");
	Scanner.close();
}
}
