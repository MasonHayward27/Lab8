import java.util.Scanner;
/**
 * Contains a main method to convert a postfix expression to a number.
 *
 * @author Mason Hayward
 * @version 12/6/2026
 */
public class PostFixCalculator
{
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
        Stack<Double> stack = new Stack<>();
        String ending = "";

        while (!ending.equalsIgnoreCase("done")) {
            System.out.print("Enter a postfix expression or DONE to end: ");
            ending = scnr.nextLine();
            if (!ending.equalsIgnoreCase("done")) {
                String[] individuals = ending.split("\\s");

                for (int i = 0; i < individuals.length; i++) {
                    if (individuals[i].equals("+") || individuals[i].equals("-") || individuals[i].equals("*") || individuals[i].equals("/")) {
                        double right = stack.pop();
                        double left = stack.pop();

                        if (individuals[i].equals("+")) {
                            stack.push(left + right);
                        }
                        else if (individuals[i].equals("-")) {
                            stack.push(left - right);
                        }
                        else if (individuals[i].equals("*")) {
                            stack.push(left * right);
                        }
                        else if (individuals[i].equals("/")) {
                            stack.push(left / right);
                        }
                    }
                    else {
                        stack.push(Double.parseDouble(individuals[i]));
                    }
                }
                System.out.println("\nThe expression " + ending + " evaluates to " + stack.pop() + ".");
                System.out.println("\nPress Enter to continue");
                scnr.nextLine();
                System.out.print("\f");
            }
        }
    }
}