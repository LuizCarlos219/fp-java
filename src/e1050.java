import java.io.IOException;
import java.util.Scanner;

public class e1050 {
 
    public static void main(String[] args) {
        // Create a Scanner object to get user input
        Scanner input = new Scanner(System.in);
       
        // Declare variables
        int sDD;
        String Ci = "";
        sDD = input.nextInt();
   
        if (sDD == 61) {
            Ci = "Brasilia";
        } else if (sDD == 71) {
            Ci = "Salvador";
        } else if (sDD == 11) {
            Ci = "Sao Paulo";
        } else if (sDD == 21) {
            Ci = "Rio de Janeiro";
        } else if (sDD == 32) {
            Ci = "Juiz de Fora";
        } else if (sDD == 19) {
            Ci = "Campinas";
        } else if (sDD == 27) {
            Ci = "Vitoria";
        } else if (sDD == 31) {
            Ci = "Belo Horizonte";
        } else {
            Ci = "DDD nao cadastrado";
        }

        System.out.println(Ci);
    }
}