import java.util.Scanner;

class TriagemChamados {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String continuar = "S";

        // Laço de repetição (comparando String de forma segura)
        while (continuar.equalsIgnoreCase("S")) {
            System.out.println("=======================================");
            System.out.println("      TRIAGEM DE CHAMADOS DE TI        ");
            System.out.println("=======================================");
            
            System.out.print("Nome do solicitante: ");
            String nomeSolicitante = scanner.nextLine();
            
            System.out.print("Descrição do problema: ");
            String descricaoProblema = scanner.nextLine();
            
            System.out.print("Nível de IMPACTO (1=Baixo, 2=Médio, 3=Alto): ");
            int impacto = scanner.nextInt();
            
            System.out.print("Nível de URGÊNCIA (1=Baixa, 2=Média, 3=Alta): ");
            int urgencia = scanner.nextInt();
            
            // Consumir a quebra de linha (Enter) que sobra após o nextInt()
            scanner.nextLine(); 
            
            String prioridade = "";
            
            // PROCESSAMENTO E REGRAS LÓGICAS (Álgebra Booleana)
            if (impacto == 3 && urgencia == 3) {
                prioridade = "CRÍTICA";
            } else if (impacto == 3 || urgencia == 3) {
                prioridade = "ALTA";
            } else if (impacto == 2 || urgencia == 2) {
                prioridade = "MÉDIA";
            } else {
                prioridade = "BAIXA";
            }
            
            // SAÍDA DE DADOS
            System.out.println("---------------------------------------");
            System.out.println("Resultado da Análise:");
            System.out.println("Chamado de: " + nomeSolicitante);
            System.out.println("Problema: " + descricaoProblema);
            System.out.println(">> PRIORIDADE DO CHAMADO: " + prioridade + " <<");
            System.out.println("---------------------------------------");
            
            System.out.print("\nDeseja analisar um novo chamado? (S/N): ");
            continuar = scanner.nextLine();
        }

        System.out.println("Sistema de triagem encerrado. Bom trabalho!");
        scanner.close();
    }
}