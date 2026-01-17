import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
           
            System.out.print("Enter first number : ");
            int x = Integer.parseInt(sc.nextLine());

            System.out.print("Enter second number : ");
            int y = Integer.parseInt(sc.nextLine());

            int z = x / y;
            System.out.println("Result of division: " + z);

            int[] arr = new int[2];

            System.out.print("Enter first array element: ");
            arr[0] = Integer.parseInt(sc.nextLine());

            System.out.print("Enter second array element: ");
            arr[1] = Integer.parseInt(sc.nextLine());

            System.out.println("Accessing 3rd element: " + arr[2]);

        }catch (ArithmeticException e) {
            System.out.println("ArithmeticException occurred: " + e);

        }catch (NumberFormatException e) {
            System.out.println("NumberFormatException occurred: " + e);

        }catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException occurred: " + e);

        }catch (Exception e) {
            System.out.println("General Exception occurred: " + e);
        }

        sc.close();
    }
}
