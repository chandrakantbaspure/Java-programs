package Java8_programs;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FirstRepeatedCharacter {
    public static void main(String[] args) {
        String str = "chandrakant";
        String[] strArray = str.split("");
        List<String> strList = Stream.of(strArray).toList();
        LinkedHashMap<String, Long> linkedHashMap = strList.stream().collect(Collectors.groupingBy(x -> x, LinkedHashMap::new, Collectors.counting()));
        linkedHashMap.entrySet().stream().filter(entry -> entry.getValue() > 1).findFirst().ifPresent(System.out::println);
    }
}
