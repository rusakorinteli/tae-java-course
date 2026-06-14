/* @author <Rusa Korinteli> */

package homework8;

public class FinallyDemo {
    public static int readNumber(String s){
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e){
            System.out.println("შეცდომა: არ არის რიცხვი");
            return -1;
        } finally {
            System.out.println("დასრულდა readNumber");
        }
    }

    public static void main(String[] args) {
        int result1 = readNumber("100");
        System.out.println("readNumber(\"100\") = " + result1);

        System.out.println();

        int result2 = readNumber("xyz");
        System.out.println("readNumber(\"xyz\") = " + result2);
    }
}
