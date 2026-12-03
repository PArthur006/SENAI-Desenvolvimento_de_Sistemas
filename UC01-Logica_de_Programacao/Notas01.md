# Unidade Curricular 01 - Lógica de Programação

> Parte 1 - Introdução à Engenharia de Software

> 29/11/2026


- [Unidade Curricular 01 - Lógica de Programação](#unidade-curricular-01---lógica-de-programação)
  - [Legislação e Propriedade Intelectual na Engenharia de Software](#legislação-e-propriedade-intelectual-na-engenharia-de-software)
    - [Como a Propriedade Intelectual é Dividida](#como-a-propriedade-intelectual-é-dividida)
    - [Como o Software é Protegido no Brasil](#como-o-software-é-protegido-no-brasil)
      - [Órgãos de Registro e Fiscalização](#órgãos-de-registro-e-fiscalização)
    - [Modelos de Licenciamento e Acesso ao Código](#modelos-de-licenciamento-e-acesso-ao-código)
    - [Contratos e Cuidados Práticos para Desenvolvedores](#contratos-e-cuidados-práticos-para-desenvolvedores)
      - [Regras de Ouro no Dia a Dia](#regras-de-ouro-no-dia-a-dia)
  - [Fundamentos do Software na Engenharia de Software](#fundamentos-do-software-na-engenharia-de-software)
    - [Artefatos de Software](#artefatos-de-software)
    - [As Camadas da Engenharia de Software](#as-camadas-da-engenharia-de-software)
    - [Classificação dos Softwares em Relação ao Hardware](#classificação-dos-softwares-em-relação-ao-hardware)
    - [Softwares Aplicativos: Prateleira vs. Sob Medida](#softwares-aplicativos-prateleira-vs-sob-medida)
    - [Visão Prática para Desenvolvedores](#visão-prática-para-desenvolvedores)
  - [Fundamentos de Sistemas Operacionais e Redes de Computadores](#fundamentos-de-sistemas-operacionais-e-redes-de-computadores)
    - [Como o Sistema Operacional Funciona](#como-o-sistema-operacional-funciona)
      - [Os Dois Papéis Principais do SO](#os-dois-papéis-principais-do-so)
      - [Arquitetura Interna](#arquitetura-interna)
      - [Arquitetura de Processadores (32 bits vs. 64 bits)](#arquitetura-de-processadores-32-bits-vs-64-bits)
    - [Fundamentos de Redes de Computadores](#fundamentos-de-redes-de-computadores)
      - [Meios de Transmissão](#meios-de-transmissão)
      - [Topologias de Rede (Como os Cabos e Nós se Conectam)](#topologias-de-rede-como-os-cabos-e-nós-se-conectam)
    - [Classificação das Redes por Alcance Geográfico](#classificação-das-redes-por-alcance-geográfico)
    - [Aplicação Prática no Dia a Dia do Desenvolvedor](#aplicação-prática-no-dia-a-dia-do-desenvolvedor)
  - [Codificação e Clean Code](#codificação-e-clean-code)
    - [Estrutura Base de um Código-Fonte](#estrutura-base-de-um-código-fonte)
    - [Princípios de Clean Code na Prática](#princípios-de-clean-code-na-prática)
    - [Exemplo Prático em C#](#exemplo-prático-em-c)
      - [Código com Débito Técnico (Anti-Pattern)](#código-com-débito-técnico-anti-pattern)
      - [Código Refatorado com Clean Code](#código-refatorado-com-clean-code)
    - [O que melhorou?](#o-que-melhorou)


## Legislação e Propriedade Intelectual na Engenharia de Software

A Propriedade Intelectual (PI) é o escudo jurídico que protege o tempo, o dinheiro e o esforço criativo investidos na criação de software. No mercado de tecnologia, ela define quem é o dono real do código-fonte, impede a pirataria e estabelece as regras de como um sistema pode ser vendido, compartilhado ou modificado.

### Como a Propriedade Intelectual é Dividida

A PI divide-se em três grandes frentes jurídicas:

* **Direito Autoral:** Protege obras intelectuais e artísticas — e é aqui que entra o **código-fonte de programas de computador**.
* **Propriedade Industrial:** Foca no mundo corporativo e comercial, protegendo marcas, patentes de invenções, desenhos industriais e segredos de negócio.
* **Proteção Sui Generis:** Cobre áreas muito específicas e híbridas, como a topografia de circuitos integrados (hardware), novas variedades de plantas (cultivares) e conhecimentos tradicionais.

---

### Como o Software é Protegido no Brasil

* **Direito Autoral, não Patente:** No Brasil, software não é patenteado como uma máquina física; ele é protegido como uma obra literária/intelectual pela **Lei do Software (Lei nº 9.609/1998)** e pela Lei de Direitos Autorais (Lei nº 9.610/1998).
* **O que a lei realmente protege:** Ela protege a forma original e criativa como você escreveu o código. Rotinas básicas, instruções simples do dia a dia da linguagem ou lógicas matemáticas genéricas não têm dono exclusivo.
* **Poder do Titular:** Ser dono dos direitos significa ter o poder legal de barrar qualquer cópia, engenharia reversa, visualização ou alteração não autorizada.

#### Órgãos de Registro e Fiscalização

* **INPI (Instituto Nacional da Propriedade Industrial):** É o órgão oficial no Brasil para registrar softwares, marcas e patentes. Registrar um sistema no INPI não é obrigatório para ter o direito, mas serve como prova oficial de autoria em caso de briga na justiça.
* **WIPO / OMPI:** Organização mundial ligada à ONU que gerencia acordos internacionais para que a proteção do seu software valha fora do país.

---

### Modelos de Licenciamento e Acesso ao Código

Nem todo código disponível na internet pode ser copiado e colado no seu projeto:

* **Repositório sem arquivo `LICENSE`:** Se você achar um código público no GitHub sem nenhuma licença explícita, **você não pode usá-lo**. Pela lei, todos os direitos são reservados ao autor, e copiar esse código para um sistema comercial configura pirataria.
* **Domínio Público:** Códigos liberados totalmente sem restrições pelo próprio criador ou cujo prazo legal de proteção já expirou.
* **Código Proprietário e Segredo Industrial:** O código fica trancado em repositórios privados e o cliente recebe apenas o sistema compilado/executável, protegendo a inteligência de negócio da empresa.

---

### Contratos e Cuidados Práticos para Desenvolvedores

#### Regras de Ouro no Dia a Dia

* **Audite dependências:** Antes de importar uma biblioteca externa ou copiar trechos de repositórios públicos para o projeto da empresa, confira a licença (MIT, Apache, GPL, etc.). Colocar código restrito dentro de um produto comercial pode gerar processos milionários para a empresa.
* **Defina tudo antes do primeiro `commit`:** Ao atuar como freelancer, consultor ou software house sob demanda, o contrato deve deixar claro se o cliente está comprando apenas o **direito de uso** (o sistema rodando) ou a **cessão total dos direitos** (recebendo o código-fonte completo para evoluir sozinho no futuro).
* **Proteja o sigilo:** Em projetos sob medida, sempre utilize termos de confidencialidade (**NDA**) para garantir que regras de negócio e algoritmos sensíveis não vazem para concorrentes.

---
---

## Fundamentos do Software na Engenharia de Software

Software não é apenas um arquivo executável ou um conjunto solto de linhas de código. Na prática profissional, ele é um produto completo de engenharia composto pelo código-fonte, pela documentação técnica, pelos projetos lógicos e por toda a infraestrutura necessária para resolver problemas reais com qualidade e confiabilidade.

### Artefatos de Software

Um **artefato** é qualquer item concreto ou digital criado durante o desenvolvimento que agrega valor ao produto final.

* **Exemplos no dia a dia:** Código-fonte, diagramas de arquitetura, protótipos de tela (UI/UX), esquemas de banco de dados, scripts de automação, manifestos de deploy (Docker/Kubernetes) e manuais de operação.

---

### As Camadas da Engenharia de Software

A construção profissional de sistemas apoia-se em quatro camadas empilhadas da base para o topo:

* **Foco na Qualidade (A Base):** É o compromisso que sustenta todo o projeto, garantindo que o sistema seja seguro, estável e livre de falhas críticas.
* **Processo:** O roteiro de trabalho da equipe. Define as etapas, os prazos, as entregas e como o time organiza o desenvolvimento (ex.: Scrum, Kanban).
* **Métodos:** O "como fazer" técnico. Inclui levantamentos de requisitos, modelagem de dados, arquitetura, padrões de código e estratégias de testes.
* **Ferramentas (O Topo):** Os recursos que automatizam e aceleram os métodos e processos, como IDEs (VS Code, Cursor), sistemas de versionamento (Git), compiladores e ferramentas de CI/CD.

---

### Classificação dos Softwares em Relação ao Hardware

| Categoria | Papel Técnico | Exemplos Práticos |
| :--- | :--- | :--- |
| **Software de Sistema (Base)** | Gerencia o hardware diretamente e cria a plataforma para outros programas rodarem. | Sistemas operacionais (Linux, Windows), compiladores, utilitários de sistema. |
| **Software Embarcado (*Firmware*)** | Instruções de baixo nível gravadas direto na memória física do componente eletrônico para iniciá-lo. | BIOS/UEFI da placa-mãe, software interno de microcontroladores (ESP32), roteadores. |
| **Drivers de Dispositivo** | Tradutores que permitem ao sistema operacional conversar com peças físicas específicas. | Drivers de placa de vídeo, impressoras, sensores e placas de rede. |
| **Software de Aplicação** | Ferramentas criadas para resolver tarefas diretas e necessidades do usuário ou da empresa. | Sistemas web, aplicativos mobile, ERPs, pipelines de dados e navegadores. |

---

### Softwares Aplicativos: Prateleira vs. Sob Medida

Ao construir ou escolher soluções para uma empresa, existem dois caminhos principais:

* **Genéricos ou de Prateleira (*COTS - Commercial Off-The-Shelf*):** Produtos prontos, vendidos em escala para o mercado geral (ex.: Pacote Office, CRMs padrão). São rápidos de implantar, mas têm pouca flexibilidade para regras de negócio muito específicas.
* **Personalizados ou Customizados:** Sistemas desenhados e programados sob medida para uma organização (ex.: o sistema próprio de logística ou o motor de dados de uma empresa). Exigem maior investimento inicial, mas entregam controle total sobre regras únicas, performance, escalabilidade e governança.

---

### Visão Prática para Desenvolvedores

* **Entregue o ecossistema, não só o script:** Em ambientes profissionais, seu trabalho não termina quando o código roda na sua máquina. O repositório precisa conter os testes, as configurações de ambiente e a documentação bem estruturados para que o sistema funcione em produção.
* **Decisão de arquitetura (Comprar vs. Construir):** Nunca reinvente a roda para problemas comuns — use ferramentas prontas (COTS ou open-source consolidados) para ganhar velocidade. Reserve o desenvolvimento customizado para o *core* do negócio, onde o diferencial competitivo, o controle de latência e a segurança dos dados justificam o esforço de engenharia.

---
---

## Fundamentos de Sistemas Operacionais e Redes de Computadores

O Sistema Operacional (SO) é o intermediário que organiza o hardware e evita que os programas briguem por memória e processador. Já as Redes de Computadores conectam máquinas isoladas para que elas troquem dados, acessem serviços na nuvem e compartilhem recursos com segurança.

---

### Como o Sistema Operacional Funciona

#### Os Dois Papéis Principais do SO

* **Máquina Estendida (Abstração):** Esconde a complexidade eletrônica das peças físicas. Em vez de você programar enviando sinais elétricos diretos para o HD ou placa de rede, o SO entrega comandos limpos e prontos para o seu código usar.
* **Gerenciador de Recursos:** Age como um guarda de trânsito, dividindo o tempo de CPU, blocos de memória RAM e acessos de disco entre dezenas de programas rodando ao mesmo tempo sem que um invada o espaço do outro.

#### Arquitetura Interna

* **Kernel (Núcleo):** É o coração do SO que roda em área protegida da memória. Controla processos, memória física/virtual, sistema de arquivos e comunicação direta com o hardware.
* **Shell (Interpretador):** É a camada de contato com o usuário — seja pela tela gráfica (GUI) ou pelo terminal de texto (CLI, como o Bash). Ele pega o que você pede e traduz para o Kernel executar.

#### Arquitetura de Processadores (32 bits vs. 64 bits)

* **32 bits (x86):** Consegue enxergar e endereçar no máximo **4 GB de memória RAM** e só roda programas compilados para 32 bits.
* **64 bits (x64):** Suporta quantidades gigantescas de memória RAM (muito além de 4 GB), roda softwares nativos de 64 bits com mais desempenho e mantém compatibilidade para rodar programas antigos de 32 bits.

---

### Fundamentos de Redes de Computadores

O objetivo de uma rede é conectar dispositivos (clientes e servidores) para compartilhar dados, arquivos e poder computacional.

#### Meios de Transmissão

* **Guiados (Cabos Físicos):**
  * *Par Trançado (Cobre):* Transmite pulsos elétricos. É o cabo de rede comum de escritórios e residências.
  * *Fibra Óptica:* Transmite pulsos de luz. Imune a interferências eletromagnéticas, atinge velocidades altíssimas e cobre longas distâncias.
* **Não Guiados (Sem Fio / Wireless):** Transmitem dados pelo ar usando ondas de rádio e sinais eletromagnéticos, garantindo mobilidade.

#### Topologias de Rede (Como os Cabos e Nós se Conectam)

* **Estrela (*Star*):** Todos os dispositivos ligam-se a um ponto central (um *Switch* ou roteador). É o padrão moderno: se um cabo romper, apenas aquele computador cai, sem derrubar o resto da rede.
* **Barramento (*Bus*):** Todos os computadores compartilham um único cabo principal em linha reta. Se esse cabo principal romper em qualquer ponto, a rede inteira para.
* **Anel (*Ring*):** Cada máquina conecta-se a duas vizinhas formando um círculo fechado, onde os dados trafegam em sequência.

---

### Classificação das Redes por Alcance Geográfico

| Sigla | Nome Completo | Alcance e Onde se Aplica | Tecnologia / Meio Típico |
| :--- | :--- | :--- | :--- |
| **PAN** | *Personal Area Network* | Alcance individual de poucos metros ao redor do usuário (fones, smartwatch, sensores próximos). | Bluetooth, USB, Zigbee |
| **LAN** | *Local Area Network* | Ambiente fechado e limitado (casa, escritório, laboratório ou andar de empresa). | Cabos de rede (UTP), Switches Ethernet |
| **WLAN** | *Wireless Local Area Network* | Rede local sem fio para mobilidade dentro de casas ou empresas. | Roteadores Wi-Fi (padrão IEEE 802.11) |
| **MAN** | *Metropolitan Area Network* | Abrange uma cidade inteira, campus universitário ou complexo industrial interligado. | Anéis metropolitanos de fibra óptica |
| **WAN** | *Wide Area Network* | Longas distâncias interligando estados, países e continentes (a própria Internet). | Links dedicados, cabos submarinos, satélites |

---

### Aplicação Prática no Dia a Dia do Desenvolvedor

* **Saia do modo `localhost`:** No seu computador, o banco de dados responde em milissegundos. Quando o sistema vai para a nuvem (atravessando uma WAN), entra a latência de rede e perda de pacotes. Suas APIs e queries precisam lidar com timeouts e requisições assíncronas.
* **Arquitetura IoT e Sensores:** Em projetos de telemetria, sensores locais coletam dados via **PAN** ou **LAN**, enviam para um *Gateway* central (topologia estrela) e esse dispositivo empacota os dados em JSON para despachar pela **WAN** até a API ou banco na nuvem.
* **Blindagem de Portas e Segurança:** Nunca deixe a porta do seu banco de dados (ex.: PostgreSQL `5432` ou SQL Server `1433`) aberta diretamente para a internet pública (**WAN**). Mantenha o banco isolado dentro da rede privada (**LAN / VPC**) e exponha para fora apenas a API protegida com HTTPS e autenticação por Token.

---
---

## Codificação e Clean Code

O código-fonte é o conjunto de instruções escritas para serem traduzidas e executadas pelo computador. Como o desenvolvimento profissional é feito em equipe, escrever código que apenas "funciona" não basta: aplicar **Clean Code** (Código Limpo) garante que outros desenvolvedores entendam, revisem e mantenham o sistema com segurança e baixo custo.

---

### Estrutura Base de um Código-Fonte

Independentemente da linguagem (C#, Python, Java), os programas estruturados são construídos sobre os mesmos blocos fundamentais:

* **Comandos (*Statements*):** Instruções individuais que mandam a máquina executar uma ação.
* **Variáveis e Constantes:** Espaços na memória usados para guardar valores que mudam ou que permanecem fixos durante a execução.
* **Estruturas Condicionais:** Tomadas de decisão (`if/else`, `switch/case`) que desviam o fluxo do programa conforme testes lógicos.
* **Laços de Repetição (*Loops*):** Estruturas (`for`, `foreach`, `while`) que repetem tarefas sem necessidade de duplicar linhas de código.
* **Sub-rotinas (Funções e Métodos):** Blocos isolados de lógica que recebem entradas (parâmetros), processam algo e devolvem um resultado.
* **Indentação e Hierarquia:** Organização visual por recuos e blocos (`{}`), deixando claro onde cada escopo começa e termina.

---

### Princípios de Clean Code na Prática

As práticas de código limpo existem para reduzir o esforço mental na hora de ler o código e evitar bugs em manutenções:

* **Nomes Claros e Autodocumentados:** Classes, métodos e variáveis devem revelar exatamente o que fazem, sem abreviações misteriosas (troque `int d;` por `int diasAteVencimento;`). Siga a convenção da linguagem — no C#, usa-se `camelCase` para variáveis/parâmetros e `PascalCase` para classes e métodos.
* **Fim dos Números Mágicos (*Magic Numbers*):** Nunca deixe números soltos sem explicação no meio da lógica (ex.: `valor * 0.15`). Guarde esses valores em constantes com nomes claros (`TaxaServicoPadrao`).
* **DRY (*Don't Repeat Yourself*):** Se você copiou e colou a mesma lógica em dois lugares diferentes, extraia-a para um método único reutilizável.
* **Responsabilidade Única:** Cada função deve fazer apenas uma coisa bem feita. Se um método valida dados, calcula imposto e salva no banco ao mesmo tempo, quebre-o em métodos menores.
* **Comentários Racionais:** Código bom explica **o que** faz por meio dos próprios nomes. Se você precisa escrever um comentário para explicar uma linha confusa, refatore o código em vez de comentá-lo. Use comentários apenas para explicar o **porquê** de uma decisão atípica de negócio ou restrição técnica.
* **Ocultamento de Informação (*Information Hiding*):** Proteja o estado interno das classes usando modificadores restritivos (`private`), expondo apenas os métodos públicos estritamente necessários para quem vai consumir aquela classe.

---

### Exemplo Prático em C#

#### Código com Débito Técnico (Anti-Pattern)

```csharp
// Exemplo degradado: nomes genéricos, magic numbers e comentários óbvios
public class Proc
{
    public double Calc(double v, int t)
    {
        // Se t for 1 soma 15 por cento
        if (t == 1)
        {
            return v + (v * 0.15); // 0.15 é taxa de serviço
        }
        return v;
    }
}
```

#### Código Refatorado com Clean Code

```csharp
namespace ServicosFinanceiros
{
    // Nomes expressam claramente a intenção de negócio
    public class CalculadoraTaxaServico
    {
        private const double TaxaServicoPadrao = 0.15;

        public double AplicarTaxaSeElegivel(double valorBase, bool possuiContratoEspecial)
        {
            if (possuiContratoEspecial)
            {
                return CalcularValorComTaxa(valorBase);
            }

            return valorBase;
        }

        private double CalcularValorComTaxa(double valorBase)
        {
            return valorBase + (valorBase * TaxaServicoPadrao);
        }
    }
}
```

### O que melhorou?

- Substituição de nomes crípticos (`Proc`, `Calc`, etc) por identificadores autoexplicativos.
- Remoção do número mágico `0.15`, encapsulado na constante `TaxaServicoPadrao`.
- Troca do parâmetro numérico genérico `int t` por um booleano direto (`possContratoEspecial`).
- Isolamento da matemática em um método privado (`CalcularValorComTaxa`), respeitando a responsabilidade única e dispensando comentários redundantes.

