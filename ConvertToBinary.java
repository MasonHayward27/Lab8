import java.util.Scanner;
/**
 * Contains a main method to convert integer numbers to binary.
 *
 * @author Mason Hayward
 * @version 12/6/2026
 */
public class ConvertToBinary
{
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
        Stack<Integer> stack = new Stack<>();
        String ending = "";
        
        while (!ending.equals("done")) {
            System.out.print("Enter an integer in [0, " + Integer.MAX_VALUE + "] or done to end: ");
            ending = scnr.nextLine();
            
            if (!ending.equalsIgnoreCase("done")) {
                int num = Integer.parseInt(ending);
                
                if (num == 0) {
                    stack.push(0);
                }
                else {
                    while (num > 0) {
                        stack.push(num % 2);
                        num = num / 2;
                    }
                }
                System.out.print("The equivalent binary number is: ");
                while (!stack.isEmpty()) {
                    System.out.print(stack.pop());
                }
                System.out.println("\nPress Enter to continue");
                scnr.nextLine();
                System.out.print("\f");
            }
        }
    }
}