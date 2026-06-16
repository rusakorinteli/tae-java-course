/* @author <Rusa Korinteli> */

package homework9;

import java.util.ArrayList;
import java.util.List;

public class ListUtilities {

    public static <T> void printList(List<T> list){
        for (T item : list){
            System.out.println(item);
        }
    }

    public static <T> T getFirst(List<T> list){
        return list.get(0);
    }

    public static void main(String[] args) {

        List<String> names = new ArrayList<>();
        names.add("Anna");
        names.add("Nino");
        names.add("Eka");

        List<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        System.out.println("String list:");
        printList(names);
        System.out.println("First: " + getFirst(names));

        System.out.println("---------------");

        System.out.println("Integer list");
        printList(numbers);
        System.out.println("First: " + getFirst(numbers));
    }


}
