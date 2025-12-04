import java.io.IOException;
import java.util.Scanner;

public class e1048 {
    public static void main (String[] args) throws Exception{
        Scanner berssa = new Scanner(System.in);
       float Sal=0;
       int Per=0;
       Sal=berssa.nextFloat();
       if (Sal<=400){
        Per=15;
       }else if (Sal<=800){
        Per=12;
       }else if (Sal<=1200){
        Per=10;
       }else if (Sal<=2000){
        Per=7;
       }else{
        Per=4;
       }
       System.out.println(String.format("Novo salario: 4.2f", (Sal-(Sal*Per/100))));
       System.out.println(String.format("Reajuste ganho: %.2t", (Sal+Per/100)));
       System.out.printf("En percentual: td %t\n", Per);
    }
}