import java.util.Scanner;

public class PrimeBetweenLimits {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter lower limit: ");
        int lower = sc.nextInt();

        System.out.print("Enter upper limit: ");
        int upper = sc.nextInt();

        int num = lower;

        System.out.println("Prime numbers between " + lower + " and " + upper + " are:");

        while (num <= upper) {

            int i = 2;
            boolean isPrime = true;

            if (num <= 1) {
                isPrime = false;
            } else {
                while (i <= num / 2) {
                    if (num % i == 0) {
                        isPrime = false;
                        break;
                    }
                    i++;
                }
            }

            if (isPrime) {
                System.out.print(num + " ");
            }

            num++;
        }
    }
}