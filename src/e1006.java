import java.io.IOException;
import java.util.Scanner;


public class e1006 {
    public static void main(String[] args) throws Exception{
        Scanner input = new Scanner(System.in);
        double A = input.nextDouble();
        double B = input. nextDouble() ;
        double C = input.nextDouble();
        double M = (A * 2 + B * 3 + C * 5) / 10;
        System.out.println(String.format("MEDIA = %.1f", M));
    }
}