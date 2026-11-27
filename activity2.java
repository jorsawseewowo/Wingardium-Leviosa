import java.util.ArrayList;

public class activity2 {
    public static void main(String[] args) {
        System.out.println("==== Lambdas ====");
        ArrayList<Integer> numbers = new ArrayList<Integer>();
        numbers.add(67);
        numbers.add(21);
        numbers.add(420);
        numbers.add(27);

        numbers.forEach( (x) -> {System.out.println(x);});
        numbers.forEach(n -> {if (n==67) System.out.println("You found 67");});
    }
}
