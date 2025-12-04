import java.io.IOException;
import java.util.Scanner;

public class e1143 {
    public static void main(String[] args) throws Exception{
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
                    
                for (int i = 1; i <= n; i++) {
                  int tres = i * i * i;
                  int dois = i * i;
            System.out.printf("%d %d %d%n", i, dois, tres);
                }
    }
    }