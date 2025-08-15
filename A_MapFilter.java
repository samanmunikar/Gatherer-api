import java.util.List;
import java.util.stream.Gatherer;

public class A_MapFilter {
    void main(String[] args) {
        var strings = List.of("one", "two", "three", "four", "five");

        Gatherer<? super String, ?, ?> mappingGatherer
                = Gatherer.of(
                (_, element, downstream) -> downstream.push(element.toUpperCase())
        );

        Gatherer<? super String, ?, ?> filteringGatherer
                = Gatherer.of(
                (_, element, downstream) -> {
                    if (element.length() == 3) {
                        return downstream.push(element.toUpperCase());
                    }
                    return true;
                }
        );
        var result = strings.stream()
//                .gather(mappingGatherer)
                .gather(filteringGatherer)
                .toList();

        System.out.println("result = " + result);
    }
}