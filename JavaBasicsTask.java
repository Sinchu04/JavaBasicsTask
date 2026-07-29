import java.util.Scanner;

public class JavaBasicsTask {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

       
        int number;
        double price = 199.99;
        char grade = 'A';
        String name = "Garrett";
        boolean isJavaFun = true;

        
        System.out.println("      JAVA BASICS TASK");
        

        System.out.println("\nVariables and Data Types");
        System.out.println("Name        : " + name);
        System.out.println("Price       : " + price);
        System.out.println("Grade       : " + grade);
        System.out.println("Java is Fun : " + isJavaFun);


        System.out.print("\nEnter a number: ");
        number = sc.nextInt();

        System.out.println("\nIf-Else Statement");

        if (number > 0) {
            System.out.println(number + " is a Positive number.");
        } else if (number < 0) {
            System.out.println(number + " is a Negative number.");
        } else {
            System.out.println("The number is Zero.");
        }

        
        System.out.print("\nEnter day number (1-7): ");
        int day = sc.nextInt();

        System.out.println("\n Switch Statement");

        switch (day) {
            case 1:
                System.out.println("Sunday");
                break;
            case 2:
                System.out.println("Monday");
                break;
            case 3:
                System.out.println("Tuesday");
                break;
            case 4:
                System.out.println("Wednesday");
                break;
            case 5:
                System.out.println("Thursday");
                break;
            case 6:
                System.out.println("Friday");
                break;
            case 7:
                System.out.println("Saturday");
                break;
            default:
                System.out.println("Invalid day number.");
        }

       
        System.out.println("\n For Loop ");
        System.out.println("First 10 Natural Numbers:");

        for (int i = 1; i <= 10; i++) {
            System.out.print(i + " ");
        }

       
        System.out.println("\n\n While Loop ");

        int i = 1;
        int sum = 0;

        while (i <= 10) {
            sum += i;
            i++;
        }

        System.out.println("Sum of numbers from 1 to 10 = " + sum);

       
        System.out.println("\n Do-While Loop ");

        int j = 10;

        do {
            System.out.print(j + " ");
            j--;
        } while (j >= 1);

        System.out.println("\n\n Operators ");

        int a = 20;
        int b = 10;

        System.out.println("Addition       : " + (a + b));
        System.out.println("Subtraction    : " + (a - b));
        System.out.println("Multiplication : " + (a * b));
        System.out.println("Division       : " + (a / b));
        System.out.println("Modulus        : " + (a % b));

        System.out.println("\nRelational Operators");
        System.out.println("a > b  : " + (a > b));
        System.out.println("a < b  : " + (a < b));
        System.out.println("a == b : " + (a == b));
        System.out.println("a != b : " + (a != b));

        System.out.println("\nLogical Operators");
        System.out.println("(a > b && b > 0) : " + (a > b && b > 0));
        System.out.println("(a < b || b > 0) : " + (a < b || b > 0));
        System.out.println("!(a == b)        : " + !(a == b));

       
        System.out.println(" Program Executed Successfully!");
       

        sc.close();
    }
}