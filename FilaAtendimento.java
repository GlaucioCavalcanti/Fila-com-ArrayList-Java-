import java.util.ArrayList;
import java.util.Scanner;

/**
 * Sistema de Fila de Atendimento para alunos
 * Utiliza ArrayList como estrutura subjacente seguindo princípio FIFO
 * 
 * @author Desenvolvedor
 * @version 1.0
 */
public class FilaAtendimento {
    
    // Constantes do menu para melhor legibilidade e manutenção
    private static final int OPCAO_INSERIR = 1;
    private static final int OPCAO_ATENDER = 2;
    private static final int OPCAO_QUANTIDADE = 3;
    private static final int OPCAO_EXIBIR = 4;
    private static final int OPCAO_BUSCAR = 5;
    private static final int OPCAO_SAIR = 6;
    
    public static void main(String[] args) {
        // Estrutura de dados principal: ArrayList simulando fila
        ArrayList<String> filaAlunos = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        
        int opcao;
        
        do {
            exibirMenu();
            opcao = lerOpcao(scanner);
            
            switch (opcao) {
                case OPCAO_INSERIR:
                    inserirAluno(filaAlunos, scanner);
                    break;
                case OPCAO_ATENDER:
                    atenderAluno(filaAlunos);
                    break;
                case OPCAO_QUANTIDADE:
                    mostrarQuantidade(filaAlunos);
                    break;
                case OPCAO_EXIBIR:
                    exibirFila(filaAlunos);
                    break;
                case OPCAO_BUSCAR:
                    buscarPosicaoAluno(filaAlunos, scanner);
                    break;
                case OPCAO_SAIR:
                    System.out.println("Encerrando sistema...");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
            
        } while (opcao != OPCAO_SAIR);
        
        scanner.close();
    }
    
    /**
     * Exibe o menu principal do sistema
     */
    private static void exibirMenu() {
        System.out.println("\n========== SISTEMA DE FILA ==========");
        System.out.println("1. Inserir aluno");
        System.out.println("2. Atender aluno");
        System.out.println("3. Mostrar quantidade");
        System.out.println("4. Exibir fila");
        System.out.println("5. Buscar posição do aluno");
        System.out.println("6. Sair");
        System.out.println("=====================================");
        System.out.print("Escolha uma opção: ");
    }
    
    /**
     * Lê e valida a opção digitada pelo usuário
     * @param scanner Scanner para leitura da entrada
     * @return opção válida entre 1 e 6
     */
    private static int lerOpcao(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.print("Digite um número válido: ");
            scanner.next();
        }
        return scanner.nextInt();
    }
    
    /**
     * Insere um novo aluno no final da fila (respeitando FIFO)
     * @param fila ArrayList que representa a fila
     * @param scanner Scanner para ler o nome do aluno
     */
    private static void inserirAluno(ArrayList<String> fila, Scanner scanner) {
        System.out.print("Digite o nome do aluno: ");
        scanner.nextLine(); // Limpa o buffer
        String nomeAluno = scanner.nextLine();
        
        // Validação: não permite nomes vazios
        if (nomeAluno.trim().isEmpty()) {
            System.out.println("Nome inválido! Operação cancelada.");
            return;
        }
        
        fila.add(nomeAluno); // Adiciona no final da fila
        System.out.println("Aluno " + nomeAluno + " inserido na fila!");
    }
    
    /**
     * Atende o primeiro aluno da fila (remove do início - princípio FIFO)
     * @param fila ArrayList que representa a fila
     */
    private static void atenderAluno(ArrayList<String> fila) {
        if (fila.isEmpty()) {
            System.out.println("Fila vazia! Não há alunos para atender.");
            return;
        }
        
        // Remove o primeiro elemento da lista (posição 0) - princípio FIFO
        String alunoAtendido = fila.remove(0);
        System.out.println("Aluno atendido: " + alunoAtendido);
    }
    
    /**
     * Exibe a quantidade atual de alunos na fila
     * @param fila ArrayList que representa a fila
     */
    private static void mostrarQuantidade(ArrayList<String> fila) {
        int quantidade = fila.size();
        if (quantidade == 0) {
            System.out.println("A fila está vazia.");
        } else if (quantidade == 1) {
            System.out.println("Há 1 aluno aguardando na fila.");
        } else {
            System.out.println("Há " + quantidade + " alunos aguardando na fila.");
        }
    }
    
    /**
     * Exibe todos os alunos da fila em ordem de atendimento
     * @param fila ArrayList que representa a fila
     */
    private static void exibirFila(ArrayList<String> fila) {
        if (fila.isEmpty()) {
            System.out.println("Fila vazia!");
            return;
        }
        
        System.out.println("\n--- FILA DE ATENDIMENTO ---");
        System.out.println("Posição | Nome do Aluno");
        System.out.println("--------|----------------");
        
        // Exibe cada aluno com sua posição na fila (base 1 para usuário)
        for (int i = 0; i < fila.size(); i++) {
            System.out.printf("   %d    | %s%n", (i + 1), fila.get(i));
        }
        System.out.println("----------------------------");
        System.out.println("Próximo a ser atendido: " + fila.get(0));
    }
    
    /**
     * Busca e exibe a posição de um aluno específico na fila
     * @param fila ArrayList que representa a fila
     * @param scanner Scanner para ler o nome do aluno
     */
    private static void buscarPosicaoAluno(ArrayList<String> fila, Scanner scanner) {
        if (fila.isEmpty()) {
            System.out.println("Fila vazia! Não há alunos para buscar.");
            return;
        }
        
        System.out.print("Digite o nome do aluno: ");
        scanner.nextLine(); // Limpa o buffer
        String nomeBusca = scanner.nextLine();
        
        if (nomeBusca.trim().isEmpty()) {
            System.out.println("Nome inválido!");
            return;
        }
        
        // Busca o aluno na fila (case-sensitive)
        int posicao = fila.indexOf(nomeBusca);
        
        if (posicao == -1) {
            System.out.println("Aluno '" + nomeBusca + "' não encontrado na fila.");
        } else {
            System.out.println("Aluno '" + nomeBusca + "' está na posição " + (posicao + 1) + " da fila.");
            
            // Informação adicional sobre tempo de espera relativo
            if (posicao == 0) {
                System.out.println("(Este aluno é o próximo a ser atendido!)");
            } else if (posicao == 1) {
                System.out.println("(Existe 1 aluno na sua frente.)");
            } else {
                System.out.println("(Existem " + posicao + " alunos na sua frente.)");
            }
        }
    }
}