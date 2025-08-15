import java.util.List;
import java.util.stream.Gatherer;

public class C_Interrupting {
    public static void main(String[] args) {
        final var numbers = List.of(1, 2, 3, 4, 5, 6, 7, 2);
        //Rejecting state
        // 1. always starts with non-rejecting
        // 2. cannot change from rejecting to non-rejecting
        // 3. switches non-rejecting to rejecting only in push stage

        class Box {
            long count = 5L;
        }
        Gatherer<Integer, ?, Integer> limit = Gatherer.ofSequential(
                Box::new,
                (box, element, downstream) -> {
                    if (box.count-- > 0L) {
                        return downstream.push(element);
                    }
                    System.out.println(downstream.isRejecting());
                    return false;
                }
        );
        var result = numbers.stream()
                .gather(limit)
                .limit(3L)
                .toList();

        System.out.println("result = " + result);
    }
}
