# Unidade Curricular 01 - Lógica de Programação

> Parte 2 - Lógica de Programação e Algoritmos

> 29/11/2026

## Algoritmos, Lógica de Programação e Tipos de Dados (com Java)

Antes de escrever qualquer código, você precisa estruturar o raciocínio. A Lógica de Programação organiza esse pensamento em **Algoritmos**: sequências finitas, ordenadas e sem margem para dupla interpretação, feitas para receber dados (**Input**), processá-los e entregar um resultado (**Output**).

---

### Fundamentos da Lógica e Propriedades de um Algoritmo

* **A ordem importa:** Em programação sequencial, a posição física de cada linha muda o resultado. Uma instrução só funciona corretamente se as etapas anteriores prepararam o terreno para ela.
* **Os três pilares de todo algoritmo:**
  * **Finitude:** Precisa ter início e fim claros, encerrando após um número finito de passos (evitando travamentos e *loops* infinitos).
  * **Determinismo (Não-Ambiguidade):** Cada instrução tem um único sentido claro para a máquina executar.
  * **Entrada e Saída (*I/O*):** Recebe zero ou mais entradas (de usuários, arquivos ou sensores) e obrigatoriamente gera uma ou mais saídas mensuráveis.

---

### Formas de Representar um Algoritmo

* **Descrição Narrativa:** Passo a passo escrito em português comum. Fácil de ler, mas muito ambíguo para virar código direto.
* **Fluxograma:** Desenho gráfico padronizado com formas geométricas (elipse para início/fim, paralelogramo para entrada, retângulo para cálculo/processamento, losango para decisão `Sim/Não` e documento para exibição).
* **Pseudocódigo (Portugol):** Meio-termo entre o português e o código real, dividido em cabeçalho, declaração de variáveis e bloco lógico. Serve para treinar a lógica sem brigar com a sintaxe rígida de um compilador.
* **Linguagem de Programação:** Código formal (como Java, Python ou C++), com regras rígidas de sintaxe que são compiladas ou interpretadas para o processador executar.

---

### Memória e Tipagem Primitiva de Dados

#### Variáveis vs. Constantes

* **Variáveis:** Espaços reservados na memória RAM que guardam valores que mudam durante a execução do programa. Exigem nome (identificador), tipo de dado e valor.
* **Constantes:** Espaços imutáveis na memória. Depois de definidas (no Java, usando a palavra-chave `final`), seu valor fica travado, protegendo regras de negócio e limites críticos contra alterações acidentais.

#### Principais Tipos Primitivos (Foco em Java)

| Categoria | Tipo em Java | O que armazena | Observação Prática |
| :--- | :--- | :--- | :--- |
| **Inteiro** | `int` / `long` | Números inteiros positivos ou negativos sem vírgula. | `int` (4 bytes) para contagens comuns; `long` (8 bytes) para IDs gigantes. |
| **Ponto Flutuante** | `float` / `double` | Números reais com casas decimais. | `double` (8 bytes) é o padrão para cálculos científicos e sensores; para dinheiro, usa-se a classe `BigDecimal`. |
| **Caractere e Texto** | `char` / `String` | `char` guarda 1 caractere (`'A'`); `String` guarda textos (`"Olá"`). | No Java, `String` é uma classe (objeto), não um tipo primitivo, e começa com letra maiúscula. |
| **Booleano** | `boolean` | Apenas dois estados: `true` ou `false`. | Base para todas as decisões condicionais (`if/else`) e flags de status. |

---

### Aplicação Prática no Dia a Dia

Em sistemas de tempo real — como leitura de sensores IoT (ex.: sensores de rodovias ou telemetria) — escolher o tipo errado destrói a confiabilidade dos dados. Se um sensor envia uma temperatura de `36.8` e você guarda em uma variável `int`, o sistema descarta o `.8` e salva `36`, distorcendo análises e modelos de IA. Além disso, em linguagens estáticas como o Java, atenção redobrada com divisões: dividir dois números inteiros (`5 / 2`) resulta em `2` e não `2.5`; para manter os decimais, ao menos um dos números precisa ser ponto flutuante (`5 / 2.0`).

---

### Comparativo Prático: Pseudocódigo vs. Java

#### 1. Representação em Pseudocódigo

```text
algoritmo "ProcessamentoSensor"
var
    leituraUm, leituraDois, mediaFinal : real;
    sensorOperacional : logico;
inicio
    escrever("Informe a primeira telemetria:");
    ler(leituraUm);
    escrever("Informe a segunda telemetria:");
    ler(leituraDois);

    mediaFinal := (leituraUm + leituraDois) / 2.0;

    se mediaFinal >= 50.0 entao
        sensorOperacional := verdadeiro;
        escrever("Status: Alerta de Sobrecarga");
    senao
        sensorOperacional := falso;
        escrever("Status: Operacao Estavel");
    fimse
fimalgoritmo
```

#### 2. Implementação em Java com Tipagem Forte

```java
package pipelinetelemetria;

public class ProcessamentoSensor {
    public static void main(String[] args) {
        // Alocação de constante imutável (final) e variáveis tipadas
        final double LIMITE_ALERTA = 50.0;

        double leituraUm = 52.4;
        double leituraDois = 48.6;

        // Processamento aritmético preservando casas decimais
        double mediaFinal = (leituraUm + leituraDois) / 2.0;

        // Avaliação lógica condicional com tipo booleano
        boolean alertaAtivo = mediaFinal >= LIMITE_ALERTA;

        if (alertaAtivo) {
            System.out.printf("[CRITICO] Media: %.2f - Disparo de protocolo de contencao.%n", mediaFinal);
        } else {
            System.out.printf("[NORMAL] Media: %.2f - Operacao estabilizada.%n", mediaFinal);
        }
    }
}
```

- **Constante (`final`):** O modificador `final` trava a variável `LIMITE_ALERTA` na memória, impedindo que qualquer treco do código altere o teto de segurança.
- **Dupla Precisão (`double`):** Mantém a exatidão das casas decimais das leituras do sensor e evita divisão inteira ao dividir por `2.0`.
- **Formatação de Saída (`printf`):** O método `System.out.printf` permite formatar a saída com `%.2f` (duas casas decimais) e quebra de linha multiplataforma (`%n`).

---
---

