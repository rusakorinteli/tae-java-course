/* @author <Rusa Korinteli> */

package homework4;

public class SumOfDigits {
    public static void main(String[] args) {
        int Year = 2000;
        int sum = 0;

        while (Year > 0) {
            sum = sum + (Year % 10);
            Year = Year / 10;
        }
        System.out.println(sum);
    }
}
