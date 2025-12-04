import java.io.IOException;
import java.util.Scanner;


public class e1002 {
    public static void main (String[] args) throws IOException{
        Scanner input = new Scanner(System.in);
        double raio = input.nextDouble();
        double area = 3.14159 * (raio * raio);
        System.out.println(String.format("A=%.4f", area)); 
    }
}