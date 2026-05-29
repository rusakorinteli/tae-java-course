/* @author <Rusa Korinteli> */

package homework4;

public class PrimeCheck {
    public static void main(String[] args) {
        int myAge = 25;
        boolean isPrime = true;

        for (int i = 2; i <= myAge / 2; i++) {
            if ( myAge % i == 0){
                isPrime = false;
                break;
            }
        }

        System.out.println(isPrime);
    }
}
