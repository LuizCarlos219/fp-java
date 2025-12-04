import java.io.IOException;
import java.util.Scanner;


public class e1008{
    public static void main (String[] args) throws Exception{
     Scanner berssa = new Scanner(System.in);
     int Nf = berssa.nextInt();
     int Th = berssa.nextInt();
     float Vh = berssa.nextFloat();
     float Sl = Th*Vh;
     System.out.println(String.format("NUMBER = %d", Nf));
     System.out.println(String.format("SALARY = U$ %.2f", Sl));
    }
}