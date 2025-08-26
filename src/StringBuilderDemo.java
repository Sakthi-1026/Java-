import java.util.Scanner;

public class StringBuilderDemo {
        public static void main(String[] args) {
            Scanner s = new Scanner(System.in);  // Create Scanner object
            System.out.println("Enter a string: ");
            String a = s.nextLine();
            StringBuilder ab= new StringBuilder(a);
            System.out.println(ab.reverse());
            System.out.println(ab.length());

        }

}
