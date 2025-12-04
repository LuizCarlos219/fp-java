import java.io.IOException;
import java.util.Scanner;

public class e11 {
 
    public static void main(String[] args) throws IOException {
        Scanner lui = new Scanner(System.in);
       
        String berssa = lui.next();
        double salarioFixo = lui.nextDouble();
        double totalVendas = lui.nextDouble();

        double comissao = totalVendas * 0.15;

        double salarioTotal = salarioFixo + comissao;

        System.out.printf("TOTAL = R$ %.2f%n", salarioTotal);
       
        lui.close();
    }
}