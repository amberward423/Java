import java.util.ArrayList;
import java.util.Comparator;

public class Main{

    public static void main(String[] args) {
        ArrayList<Person> people = new ArrayList<Person>();
        Person person = new Person("Amber", 25, "Atlanta");
        Person person1 = new Person("Jeff", 25, "Atlanta");
        Person person2 = new Person("George", 35, "St. Louis");
        Person person3 = new Person("Stacy", 35, "Memphis");

        people.add(person);
        people.add(person1);
        people.add(person2);
        people.add(person3);


        people.sort((a, b) -> {
            return Integer.compare(a.getAge(), b.getAge());
        });

        people.removeIf((p) -> {
            return !p.getCity().equals("Atlanta");

        });


        for ( Person p : people) {
            System.out.println(p.getName());
            System.out.println(p.getAge());
            System.out.println(p.getCity());
        }



    }
}
