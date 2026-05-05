package job.change;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CustomerDatabase {

    public static List<Customer> getAll() {
        return Stream.of(
                new Customer(101, "Anna1", Arrays.asList("1234543", "2356543")),
                new Customer(102, "Anna2", Arrays.asList("1234543", "2356543")),
                new Customer(103, "Anna3", Arrays.asList("1234543", "2356543")),
                new Customer(104, "Anna4", Arrays.asList("1234543", "2356543")),
                new Customer(105, "Anna5", Arrays.asList("1234543", "2356543"))).collect(Collectors.toList());
    }
}
