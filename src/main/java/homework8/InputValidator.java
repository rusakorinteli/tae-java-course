/* @author <Rusa Korinteli> */

package homework8;

public class InputValidator {
    public static int processAge(String input) throws NumberFormatException, IllegalArgumentException {
        int age = Integer.parseInt(input);

        if (age < 0){
            throw new IllegalArgumentException("ასაკი არ შეიძლება იყოს უარყოფითი");
        }

        return age * 12;
    }

    public static void main(String[] args) {
        try {
            int result = processAge("25");
            System.out.println("25 წელი = " + result + " თვე");
        } catch (NumberFormatException e){
            System.out.println("შეცდომა: შეყვანილი მნიშვნელობა არ არის რიცხვი");
        } catch (IllegalArgumentException e){
            System.out.println("შეცდომა: " + e.getMessage());
        }

        try {
            int result = processAge("-5");
            System.out.println(result);
        } catch (NumberFormatException e){
            System.out.println("შეცდომა: შეყვანილი მნიშვნელობა არ არის რიცხვი");
        } catch (IllegalArgumentException e){
            System.out.println("შეცდომა: " + e.getMessage());
        }

        try {
            int result = processAge("abc");
            System.out.println(result);
        } catch (NumberFormatException e){
            System.out.println("შეცდომა: შეყვანილი მნიშვნელობა არ არის რიცხვი");
        } catch (IllegalArgumentException e){
            System.out.println("შეცდომა: " + e.getMessage());
        }
    }
}
