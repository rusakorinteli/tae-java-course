/* @author <Rusa Korinteli> */

package homework8;

public class DivisionCalculator {
    public  static int safeDivide(int a, int b){
        try {
            return a/b;
        } catch (ArithmeticException e){
            System.out.println("ნულზე გაყოფა");
            return 0;
        }
    }

    public static void main(String[] args) {
        int result1 = safeDivide(10, 2);
        System.out.println("safeDevide(10, 2) = " + result1);

        int result2 = safeDivide(5, 0);
        System.out.println("safeDevide(5, 0) = " + result2);
    }
}
