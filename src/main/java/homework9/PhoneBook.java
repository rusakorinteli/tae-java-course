/* @author <Rusa Korinteli> */

package homework9;

import java.util.HashMap;
import java.util.HashSet;

public class PhoneBook {

    public static String findPhone(HashMap<String, String> phoneBook, String name){
        if (phoneBook.containsKey(name)){
            return phoneBook.get(name);
        }else {
            return "არ მოიძებნა";
        }
    }

    public static void main(String[] args) {
        HashMap<String, String> phoneBook = new HashMap<>();

        phoneBook.put("Rusudan", "599 03 86 87");
        phoneBook.put("Anna", "599 11 22 33");
        phoneBook.put("Giorgi", "599 44 55 66");
        phoneBook.put("Eka", "599 77 88 99");

        System.out.println("Anna: " + findPhone(phoneBook, "Anna"));
        System.out.println("Nino: " + findPhone(phoneBook, "Nino"));

        System.out.println("\nPhone Book:");
        for (String key : phoneBook.keySet()){
            System.out.println(key + " -> " + phoneBook.get(key));
        }
    }
}
