import java.util.ArrayList;

public class Numbers {

    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<Integer>();

        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        numbers.add(4);
        numbers.add(5);
        numbers.add(6);
        numbers.add(7);

        numbers.removeIf((number) -> {
            return number % 2 == 0;

        });

        numbers.replaceAll((number) -> {
            return number * 2;
        });

        int [] sum =  {0};

        numbers.forEach((number)-> {
          sum [0] += number;
      });

        System.out.println("Your sum is : " + sum[0]);


    }
}
