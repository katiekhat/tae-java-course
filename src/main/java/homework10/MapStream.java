/** @author <Ketevan Khatiashvili> */
package homework10;

import java.util.List;
import java.util.stream.Collectors;

public class MapStream {
    public static void main(String[] args) {
        List<String> names = List.of("Anna", "Beka", "Cita");
        List<String> upperCaseNames=names.stream().map(String::toUpperCase).collect(Collectors.toList());
        List<Integer> lengths = names.stream().map(name -> name.length()).collect(Collectors.toList());

        System.out.println(upperCaseNames);
        System.out.println(lengths);
    }
}
