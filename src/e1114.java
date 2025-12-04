
import java.io.IOException;
import java.util.Scanner;

public class e1114 {
    public static void main(String[] args) throws Exception{
        Scanner berssa = new Scanner(System.in);
        int senhaCorreta = 2002;
        int senhaDigitada;

        while (true) {
            senhaDigitada = berssa.nextInt();

            if (senhaDigitada == senhaCorreta) {
                System.out.println(String.format("Acesso Permitido"));
                break;
            } else {
                System.out.println(String.format("Senha Invalida"));
            }
        }
        berssa.close();
    }
}