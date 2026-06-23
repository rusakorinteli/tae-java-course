/* @author <Rusa Korinteli */

package homework10;

import java.util.List;
import java.util.stream.Collectors;

public class MethodRef {
    public static void main(String[] args) {
        List<String> names = List.of("Rusa", "Anna", "Beka");
        names.forEach(System.out::println);

        List<String> upperCase = names.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());
        System.out.println(upperCase);

        List<String> nums = List.of("1", "2", "3");

        List<Integer> parsed = nums.stream()
                .map(Integer::parseInt)
                .collect(Collectors.toList());
        System.out.println(parsed);
    }
}
