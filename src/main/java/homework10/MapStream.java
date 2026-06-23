/* @author <Rusa Korinteli */

package homework10;

import java.util.List;
import java.util.stream.Collectors;

public class MapStream {
    public static void main(String[] args) {
        List<String> names = List.of("Anna", "Beka", "Cita");
        List<String> upperCase = names.stream().map(name -> name.toUpperCase()).collect(Collectors.toList());

        List<Integer > Length = names.stream().map(name -> name.length()).collect(Collectors.toList());

        System.out.println(upperCase);
        System.out.println(Length);

    }

}
