import java.util.Arrays;
import java.util.stream.Stream;
import java.util.List;


public class FilterDoubleSum {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1,2,3,4,5);
        Stream stream = numbers.stream();
        System.out.println(
               numbers.stream()
                       .filter(number -> number % 2 != 0 )
                       .mapToInt(number -> number * 2)
                       .reduce(0, (subtotal, element) -> subtotal+element));




    }
    }
