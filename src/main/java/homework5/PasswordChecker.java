/* @author <Rusa Korinteli> */

package homework5;

public class PasswordChecker {

    public static boolean isStrong(String password){
        boolean hasDigit = false;
        boolean hasUppercase = false;

        if (password.length() < 8){
            return false;
        }

        for (int i = 0; i < password.length(); i++){
            char ch = password.charAt(i);

            if (Character.isDigit(ch)){
                hasDigit = true;
            }
            if (Character.isUpperCase(ch)){
                hasUppercase = true;
            }
        }
        return hasDigit && hasUppercase;
    }
    public static void main(String[] args) {
        System.out.println(isStrong("Hello123"));
        System.out.println(isStrong("hello"));
        System.out.println(isStrong("HELLO123"));
    }

}
