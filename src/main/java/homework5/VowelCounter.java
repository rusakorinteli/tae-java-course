/* @author <Rusa Korinteli> */

package homework5;

public class VowelCounter {

    public static int countVowels(String s){
        int count = 0;
        for (int i = 0; i < s.length(); i++){
            char vow = Character.toLowerCase(s.charAt(i));
            switch (vow) {
                case 'a' :
                case 'e' :
                case 'i' :
                case 'o' :
                case 'u' :
                    count++;
                    break;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        String fullName = "Rusa Korinteli";
        System.out.println("Vowels: " + countVowels(fullName));
    }
}
