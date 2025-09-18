import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int myNumber;
        int result;
        while(true) {
            System.out.print("Enter a number: ");
            if(scanner.hasNextInt()) {
                myNumber = result = scanner.nextInt();
                scanner.close();
                break;
            } else {
                System.out.println("It must be a whole number!");
                scanner.next();
            }
        }
        for(int fact = 1; fact < myNumber; fact++) {
            result = result * fact;
        }
        System.out.printf("Factorial of %d: %d", myNumber, result);
    }
}