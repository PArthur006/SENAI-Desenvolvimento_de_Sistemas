algoritmo "TriagemInteligenteChamados"
// Disciplina  : Lógica de Programação
// Descrição   : Classifica chamados de TI por prioridade com base em impacto e urgência.

var
   // Declaração de Variáveis
   nomeSolicitante: caractere
   descricaoProblema: caractere
   impacto: inteiro
   urgencia: inteiro
   prioridade: caractere
   continuar: caractere

inicio
   // Inicializa a variável de controle para forçar a entrada no laço
   continuar <- "S"

   // Laço de repetição para analisar múltiplos chamados
   enquanto (continuar = "S") ou (continuar = "s") faca
      
      limpatela
      escreval("=======================================")
      escreval("      TRIAGEM DE CHAMADOS DE TI        ")
      escreval("=======================================")
      escreval("")
      
      // ENTRADA DE DADOS COM QUEBRA DE LINHA FORÇADA
      escreva("Nome do solicitante: ")
      leia(nomeSolicitante)
      escreval("")
      
      escreva("Descrição do problema: ")
      leia(descricaoProblema)
      escreval("")
      
      escreva("Nível de IMPACTO (1=Baixo, 2=Médio, 3=Alto): ")
      leia(impacto)
      escreval("")
      
      escreva("Nível de URGÊNCIA (1=Baixa, 2=Média, 3=Alta): ")
      leia(urgencia)
      escreval("")
      
      // PROCESSAMENTO E REGRAS LÓGICAS
      se (impacto = 3) e (urgencia = 3) entao
         prioridade <- "CRÍTICA"
      senao
         se (impacto = 3) ou (urgencia = 3) entao
            prioridade <- "ALTA"
         senao
            se (impacto = 2) ou (urgencia = 2) entao
               prioridade <- "MÉDIA"
            senao
               prioridade <- "BAIXA"
            fimse
         fimse
      fimse
      
      // SAÍDA DE DADOS
      limpatela
      escreval("---------------------------------------")
      escreval("Resultado da Análise:")
      escreval("Chamado de: ", nomeSolicitante)
      escreval("Problema: ", descricaoProblema)
      escreval(">> PRIORIDADE DO CHAMADO: ", prioridade, " <<")
      escreval("---------------------------------------")
      
      // PERGUNTA DE CONTROLE DO LAÇO
      escreval("")
      escreva("Deseja analisar um novo chamado? (S/N): ")
      leia(continuar)
      
   fimenquanto
   
   escreval("")
   escreval("Sistema de triagem encerrado. Bom trabalho!")

fimalgoritmo