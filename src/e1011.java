import java.io.IOException;
import java.util.Scanner;


public class e1011{
    public static void main (String[] args) throws Exception{
     Scanner berssa = new Scanner(System.in);
        double raio = berssa.nextDouble();
        double Volume = ((4.0/3) * 3.14159 * raio*raio*raio);
        System.out.println(String.format("VOLUME = %.3f", Volume)); 
    }
} 