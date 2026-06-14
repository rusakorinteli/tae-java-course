/* @author <Rusa Korinteli> */

package homework8;

public class StringToNumber {
    public static int parseSafe(String s){
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e){
            System.out.println("არ არის რიცხვი: " + s);
            return 0;
        }
    }

    public static void main(String[] args) {
        int result1 = parseSafe("42");
        System.out.println("parseSafe(\"42\") = " + result1);

        int result2 = parseSafe("abc");
        System.out.println("parseSafe(\"abc\") = " + result2);

        int result3 = parseSafe("");
        System.out.println("parseSafe(\"\") = " + result3);
    }
}
