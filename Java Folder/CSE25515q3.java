import java.util.Scanner;

public class GradeChecker{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		System.out.print("Enter your mark: ");
		int mark = input.nextInt();
		if(mark>95){
			System.out.println(mark+": O grade");
		}else if(mark>=90){
			System.out.println(mark+": A+ grade");
		}else if(mark>=85){
			System.out.println(mark+": A grade");
		}else if(mark>=80){
			System.out.println(mark+": B+ grade");
		}else if(mark>=75){
			System.out.println(mark+": B grade");
		}else if(mark>=70){
			System.out.println(mark+": C grade");
		}else if(mark>=50){
			System.out.println(mark+": P grade");
		}else{
			System.out.println(mark+": F grade");
		}
	}
}