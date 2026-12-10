import java.util.Arrays;
import java.util.stream.IntStream;

public class ArrayAverage {
    public static void main(String[] args) {
        int [] numbers = {1,2,3,4,5,6,7,8,9,10};
        IntStream stream = Arrays.stream(numbers);
        System.out.println(stream.average().orElse(0.0));
    }
    }

