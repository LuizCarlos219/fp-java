import java.util.*;

public class tretr {

    // Classe Carta
    static class Carta {
        String valor, naipe;
        Carta(String v, String n) { valor = v; naipe = n; }
        public String toString() { return valor + " de " + naipe; }
    }

    // Função para criar baralho
    static List<Carta> criarBaralho() {
        String[] naipes = {"Copas","Espadas","Ouros","Paus"};
        String[] valores = {"2","3","4","5","6","7","8","9","10","J","Q","K","A"};
        List<Carta> baralho = new ArrayList<>();
        for(String n : naipes)
            for(String v : valores)
                baralho.add(new Carta(v,n));
        Collections.shuffle(baralho);
        return baralho;
    }

    // Função para mostrar a mão
    static void mostrarMao(List<Carta> mao) {
        for(Carta c : mao) System.out.println(c);
    }

    // Função para avaliar a mão (simplificado: apenas soma de valores)
    static int avaliarMao(List<Carta> mao) {
        Map<String,Integer> valorCarta = new HashMap<>();
        String[] valores = {"2","3","4","5","6","7","8","9","10","J","Q","K","A"};
        for(int i=0;i<valores.length;i++) valorCarta.put(valores[i],i+2);
        int soma = 0;
        for(Carta c : mao) soma += valorCarta.get(c.valor);
        return soma;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        while(true) {
            List<Carta> baralho = criarBaralho();
            List<Carta> maoJogador = new ArrayList<>();
            List<Carta> maoComputador = new ArrayList<>();

            // Distribuir 5 cartas
            for(int i=0;i<5;i++){
                maoJogador.add(baralho.remove(0));
                maoComputador.add(baralho.remove(0));
            }

            System.out.println("Sua mão:");
            mostrarMao(maoJogador);

            // Troca simples (opcional)
            System.out.print("Deseja trocar alguma carta? (0-não / 1-sim): ");
            int troca = sc.nextInt();
            if(troca == 1) {
                System.out.print("Quantas cartas trocar? ");
                int qtd = sc.nextInt();
                for(int i=0;i<qtd;i++){
                    System.out.print("Informe índice da carta (0-4): ");
                    int idx = sc.nextInt();
                    maoJogador.set(idx, baralho.remove(0));
                }
                System.out.println("Nova mão:");
                mostrarMao(maoJogador);
            }

            // Avaliar mãos
            int pontosJogador = avaliarMao(maoJogador);
            int pontosComputador = avaliarMao(maoComputador);

            System.out.println("Mão do computador:");
            mostrarMao(maoComputador);

            if(pontosJogador > pontosComputador) System.out.println("Você venceu!");
            else if(pontosJogador < pontosComputador) System.out.println("Você perdeu!");
            else System.out.println("Empate!");

            System.out.print("Jogar novamente? (1-sim / 0-não): ");
            int opcao = sc.nextInt();
            if(opcao == 0) break;
        }

        sc.close();
    }
}
