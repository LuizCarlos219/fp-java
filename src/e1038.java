import java.io.IOException;
import java.util.Scanner;

public class e1038
 {
           public static void main (String[] args) throws Exception{
        Scanner scanner = new Scanner(System.in);

        
        int item = scanner.nextInt();
        int quantidade = scanner.nextInt();
        double total = 0;

        if (item == 1) {
            total = quantidade * 4.0;
        } else if (item == 2) {
            total = quantidade * 4.5;
        } else if (item == 3) {
            total = quantidade * 5.0;
        } else if (item == 4) {
            total = quantidade * 2.0;
        } else if (item == 5) {
            total = quantidade * 1.5;
        }

        
         System.out.printf("Total: R$ %.2f%n", total);

    }
}
