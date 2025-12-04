/*
# Projeto: Uno de Mineiro.
# Luiz Carlos Oliveira Neto.
# (Teve ajuda de ia e modficado de acordo com as exigencias).
*/
import java.util.*; // Importação de bibliotecas (Scanner, ArrayList, Collections)

// 6. CLASSE / OBJETO: Carta
class Carta {
    String cor;   // 1. VARIÁVEL: cor da carta
    int numero;   // 1. VARIÁVEL: número da carta

    // 4. FUNÇÃO: construtor da carta
    Carta(String c, int n){
        cor = c;      // 8. OPERADOR: atribuição
        numero = n;   // 8. OPERADOR: atribuição
    }

    // 4. FUNÇÃO: retorna a carta como String
    public String toString(){
        return cor + " " + numero; // 8. OPERADOR: concatenação +
    }
}

// 6. CLASSE / OBJETO: Jogador
class Jogador {
    String nome;                      // 1. VARIÁVEL: nome do jogador
    ArrayList<Carta> mao = new ArrayList<>(); // 5. ARRAY / LISTA: mão do jogador

    // 4. FUNÇÃO: construtor do jogador
    Jogador(String n){
        nome = n; // 8. OPERADOR: atribuição
    }
}

// CLASSE PRINCIPAL (nome válido)
public class UNODMineiro {

    // 1. VARIÁVEIS GLOBAIS
    static Scanner in = new Scanner(System.in);       // 7. Entrada do usuário
    static ArrayList<Carta> baralho = new ArrayList<>(); // 5. Lista para baralho
    static Carta topo;                                // Carta no topo da pilha
    static ArrayList<Carta> descarte = new ArrayList<>(); // 5. Lista de descarte

    public static void main(String[] args) {

        // 1. Variáveis + 6. Objetos
        Jogador humano = new Jogador("Você");
        Jogador computador = new Jogador("Beta");

        inicializarBaralho();           // 4. FUNÇÃO: cria as cartas
        Collections.shuffle(baralho);   // 5. Lista + FUNÇÃO: embaralhar baralho

        // 3. LOOP: distribuir 5 cartas para cada jogador
        for(int i=0;i<5;i++){
            humano.mao.add(baralho.remove(0));       // 8. OPERADOR: remove e adiciona
            computador.mao.add(baralho.remove(0));
        }

        topo = baralho.remove(0); // 1. VARIÁVEL: carta inicial da pilha

        // 3. LOOP principal do jogo
        while(true){
            System.out.println("\nCarta no topo jogue logo: " + topo); // 7. Saída
            mostrarMao(humano);                                        // 4. FUNÇÃO

            // Turno humano
            jogarTurno(humano);

            // 2. CONDICIONAL: verificar vitória do humano
            if(humano.mao.size() == 0){
                System.out.println("Tú ganhou zé!"); // 7. Saída
                break; // 3. LOOP: sair do loop principal
            }

            // Turno computador
            jogarTurno(computador);

            // 2. CONDICIONAL: verificar vitória do computador
            if(computador.mao.size() == 0){
                System.out.println("Beta venceu!"); // 7. Saída
                break; // 3. LOOP
            }
        }

        in.close(); // 7. Entrada/Saída: fechar Scanner
    }

    // 4. FUNÇÃO: inicializa o baralho com cores e números
    static void inicializarBaralho(){
        String[] cores = {"Bordo","Musgo","Marinho","Dourado"}; // 5. ARRAY
        for(String c: cores)  // 3. LOOP
            for(int i=0; i<=9; i++) // 3. LOOP + 8. OPERADOR <=
                baralho.add(new Carta(c,i)); // 6. OBJETO + 8. OPERADOR +
    }

    // 4. FUNÇÃO: mostrar mão do jogador
    static void mostrarMao(Jogador j){
        System.out.println(j.nome + " sua mão zé:");
        for(int i=0; i<j.mao.size(); i++) // 3. LOOP
            System.out.println(i + ": " + j.mao.get(i)); // 5. Lista + 7. Saída + 8. OPERADOR +
    }

    // 4. FUNÇÃO: turno do jogador
    static void jogarTurno(Jogador j){
        if(j.nome.equals("Você")){ // 2. CONDICIONAL
            System.out.print("Escolha uma logo para jogar: "); // 7. Saída
            int escolha = in.nextInt(); // 1. VARIÁVEL + 7. Entrada
            Carta c = j.mao.get(escolha); // 5. ARRAY / LISTA
            if(validaJogada(c)){ // 2. CONDICIONAL + 8. OPERADOR ==
                topo = c;        // 1. VARIÁVEL
                j.mao.remove(escolha); // 5. ARRAY / LISTA
            } else {
                System.out.println("Jogada errada bobão!"); // 7. Saída
            }
        } else {
            // Computador joga primeira carta válida
            boolean jogou = false; // 1. VARIÁVEL
            for(int i=0; i<j.mao.size(); i++){ // 3. LOOP
                Carta c = j.mao.get(i); // 5. ARRAY / LISTA
                if(validaJogada(c)){   // 2. CONDICIONAL
                    topo = c;           // 1. VARIÁVEL
                    j.mao.remove(i);    // 5. ARRAY / LISTA
                    jogou = true;       // 1. VARIÁVEL
                    break;              // 3. LOOP: interrompe após jogar
                }
            }
            if(!jogou) System.out.println("Beta passou a vez."); // 2. CONDICIONAL + 7. Saída
        }
    }

    // 4. FUNÇÃO: valida se a carta pode ser jogada
    static boolean validaJogada(Carta c){
        // 2. CONDICIONAL + 8. OPERADORES
        return c.cor.equals(topo.cor) || c.numero == topo.numero;
    }
}
