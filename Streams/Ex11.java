import java.util.List;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Ex11{
    public static void main(String[] args) {
        List<String> names = List.of(
        "Animesh",
        "Raj",
        "Kajal",
        "Tanvi"
        );

        List<String> result = names.stream()
                    .map(s -> s.toUpperCase())
                    .collect(Collectors.toList());

        System.out.println(result);

        List<String> result2 = names.stream()
                    .filter(s -> s.length()>4)
                    .collect(Collectors.toList());

        System.out.println(result2);

        String result3 = names.stream()
                        .collect(Collectors.joining(" - "));

        System.out.println(result3);

        List<Integer> nums = List.of(1,2,3,4,5,6,7,8);

        Map<Boolean, List<Integer>> result4 = nums.stream()
                                            .collect(Collectors.partitioningBy(
                                                n -> n%2 == 0
                                            )); 

        System.out.println(result4);

    }
}