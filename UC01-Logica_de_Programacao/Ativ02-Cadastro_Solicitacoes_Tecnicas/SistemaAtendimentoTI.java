import java.util.Scanner;
import java.util.Locale;

/**
 * ESTRUTURA DE REGISTRO
 * Classe modelo que atua como o "molde" para a criação de objetos do tipo SolicitacaoTecnica.
 */
class Solicitacao {
    private int numeroIdentificador;
    private String nomeSolicitante;
    private String equipamento;
    private String descricao;
    private String prioridade;

    // Construtor
    public Solicitacao(int id, String nome, String equipamento, String descricao, String prioridade) {
        this.numeroIdentificador = id;
        this.nomeSolicitante = nome;
        this.equipamento = equipamento;
        this.descricao = descricao;
        this.prioridade = prioridade;
    }

    public int getNumeroIdentificador() {
        return numeroIdentificador;
    }

    /*
     * Método para exibição padronizada do registro */
    @Override 
    public String toString() {
        return String.format("[ID: %03d] Prioridade: %-6s | Solicitante: %-15s | Equipamento: %-20s | Descrição: %-15s", numeroIdentificador, prioridade, nomeSolicitante, equipamento, descricao);
    }
}

/*
 * ESTRUTURA DE ARMAZENAMENTO
 */
class GerenciadorSolicitacoes {
    // Vetor para armazenar as solicitações
    private Solicitacao[] filaAtendimentos;
    private int quantidadeAtual;
    private final int CAPACIDADE_MAXIMA = 50;

    // Construtor
    public GerenciadorSolicitacoes() {
        this.filaAtendimentos = new Solicitacao[CAPACIDADE_MAXIMA];
        this.quantidadeAtual = 0;
    }

    // Módulo de Cadastro
    public boolean cadastrarSolicitacao(int id, String nome, String equipamento, String descricao, String prioridade) {
        if (quantidadeAtual < CAPACIDADE_MAXIMA) {
            Solicitacao nova = new Solicitacao(id, nome, equipamento, descricao, prioridade);
            filaAtendimentos[quantidadeAtual] = nova;
            quantidadeAtual++;
            return true;
        }
        return false; // Fila cheia
    }

    // Módulo de Exibição
    public void exibirSolicitacoes() {
        System.out.println("\n=== LISTA DE SOLICITAÇÕES CADASTRADAS ===");
        if (quantidadeAtual == 0) {
            System.out.println("Nenhuma solicitação técnica cadastrada no momento.");
        } else {
            // Itera apenas pelas posições do vetor que estão preenchidas
            for (int i = 0; i < quantidadeAtual; i++) {
                System.out.println(filaAtendimentos[i].toString());
            }
        }
        System.out.println("=========================================\n");
    }
}

/**
 * Classe Main
 */
public class SistemaAtendimentoTI {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GerenciadorSolicitacoes gerenciador =new GerenciadorSolicitacoes();

        int opcao = 0;
        int contadorId = 1;

        // Dados de teste 
        gerenciador.cadastrarSolicitacao(contadorId++, "Pedro Arthur", "Dell Inspiron", "Tela Azul", "ALTA");
        gerenciador.cadastrarSolicitacao(contadorId++, "João Silva", "Redmi Note", "Não conecta Wi-Fi", "MÉDIA");

        System.out.println("Bem vindo ao Sistema de Triagem e Atendimento de TI");

        do {
            System.out.println("\nMenu Principal:");
            System.out.println("1 - Cadastrar nova solicitação técnica");;
            System.out.println("2 - Exibir todas as solicitações");
            System.out.println("0 - Sair do sistema");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                opcao = -1;
            }

            switch (opcao) {
                case 1:
                    System.out.println("\n-- NOVO CADASTRO --");
                    System.out.print("Nome do Solicitante: ");
                    String nome = scanner.nextLine();

                    System.out.print("Equipamento: ");
                    String equip = scanner.nextLine();
                    
                    System.out.print("Descrição resumida do problema: ");
                    String desc = scanner.nextLine();
                    
                    // Verificação para valor de prioridade
                    String prioridade;
                    do {
                        System.out.print("Prioridade (ALTA, MÉDIA, BAIXA): ");
                        prioridade = scanner.nextLine().trim().toUpperCase(Locale.ROOT);
                        prioridade = prioridade.toUpperCase();
                    } while (!prioridade.equals("ALTA") 
                        && !prioridade.equals("MÉDIA") && !prioridade.equals("MEDIA")
                        && !prioridade.equals("BAIXA"));
                    
                    boolean sucesso = gerenciador.cadastrarSolicitacao(contadorId, nome, equip, desc, prioridade);
                    
                    if (sucesso) {
                        System.out.println("-> Solicitação Nº " + contadorId + " cadastrada com sucesso!");
                        contadorId++;
                    } else {
                        System.out.println("-> ERRO: Fila de atendimento lotada.");
                    }
                    break;
                
                case 2:
                    gerenciador.exibirSolicitacoes();
                    break;
                    
                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);

        scanner.close();
    }
}