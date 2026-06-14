/* @author <Rusa Korinteli> */

package homework8;

public class NullCheck {
    public static int safeLength(String s){
        try {
            return s.length();
        } catch (NullPointerException e){
            System.out.println("null სტრიქონი");
            return 0;
        }
    }

    public static void main(String[] args) {
        int result1 = safeLength("Hello");
        System.out.println("safeLength(\"Hello\") = " + result1);

        int result2 = safeLength(null);
        System.out.println("safeLength(\"Hello\") = " + result2);
    }
}
