import java.io.IOException;
import java.util.Scanner;


public class e1005{
    public static void main (String[] args) throws Exception{
        Scanner berssa = new Scanner(System.in);
        double n1 = berssa.nextDouble();
        double n2 = berssa.nextDouble();
        double M = ((n1*3.5)+(n2*7.5))/11;
        System.out.println(String.format("MEDIA = %.5f", M)); 
    }
}