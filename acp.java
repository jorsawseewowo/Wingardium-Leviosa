import java.util.Arrays;

public class acp {
    public static void main(String[] args) {
        String[] names = { "Alice", "Bob", "Charlie", "David", "Emma" };

        String searchName = "Charlie";

        boolean found = Arrays.stream(names)
                .anyMatch(name -> name.equals(searchName));

        if (found) {
            System.out.println(searchName + " found in the array.");
        } else {
            System.out.println(searchName + " not found in the array.");
        }
    }
}