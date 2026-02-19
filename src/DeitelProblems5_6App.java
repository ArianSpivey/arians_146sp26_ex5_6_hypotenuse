import java.util.Scanner;

/**
 *
 * @author ARIANS
 */
public class DeitelProblems5_6App {

    /* INTIALIZATION PHASE */

    public static double hypotenuse(double side1, double side2) {
        return Math.sqrt(Math.pow(side1, 2) + Math.pow(side2, 2));
    }

    public static boolean isMultiple(int first, int second) {
        return second % first == 0;
    }

    public static boolean isEven(int number) {
        return number % 2 == 0;
    }

    public static void squareOfAsterisks(int side) {
        for (int i = 0; i < side; i++) {
            for (int j = 0; j < side; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void squareOfAsterisks(int side, char fillCharacter) {
        for (int i = 0; i < side; i++) {
            for (int j = 0; j < side; j++) {
                System.out.print(fillCharacter);
            }
            System.out.println();
        }
    }

   
    /*Proccessing Phase */
   
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        double side1, side2;
        int firstInt, secondInt, number, side;
        char fill;

        System.out.print("Enter side 1: ");
        side1 = input.nextDouble();

        System.out.print("Enter side 2: ");
        side2 = input.nextDouble();

        System.out.println("Hypotenuse = " + hypotenuse(side1, side2));

        System.out.print("\nEnter first integer: ");
        firstInt = input.nextInt();

        System.out.print("Enter second integer: ");
        secondInt = input.nextInt();

        if (isMultiple(firstInt, secondInt))
            System.out.println(secondInt + " IS a multiple of " + firstInt);
        else
            System.out.println(secondInt + " is NOT a multiple of " + firstInt);

        System.out.print("\nEnter an integer to test even/odd: ");
        number = input.nextInt();

        if (isEven(number))
            System.out.println(number + " is even");
        else
            System.out.println(number + " is odd");
        /*Termination Phase */
        System.out.print("\nEnter side length for square: ");
        side = input.nextInt();

        System.out.println("Square of asterisks:");
        squareOfAsterisks(side);

        System.out.print("\nEnter fill character: ");
        fill = input.next().charAt(0);

        System.out.println("Square using '" + fill + "':");
        squareOfAsterisks(side, fill);

       
    }
}

