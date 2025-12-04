import java.io.IOException;
import java.util.Scanner;

public class e1035 {

    public static void main(String[] args) throws Exception{
        Scanner scanner = new Scanner(System.in);

      
        
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();
        int d = scanner.nextInt();

        if (b > c && d > a && c + d > a + b && c >= 0 && d >= 0 && a % 2 == 0) {
            System.out.printf("Valores aceitos%n"); 
        } else {
            System.out.printf("Valores nao aceitos%n");
        
        scanner.close(); 
    }
}
}
