# ☕ DIO Java - Exercícios Práticos

```text
 ██╗ ██████╗  ██████╗ ██████╗ ██████╗ ███████╗██╗   ██╗
 ██║██╔════╝ ██╔═══██╗██╔══██╗██╔══██╗██╔════╝██║   ██║
 ██║██║  ███╗██║   ██║██████╔╝██║  ██║█████╗  ██║   ██║
 ██║██║   ██║██║   ██║██╔══██╗██║  ██║██╔══╝  ╚██╗ ██╔╝
 ██║╚██████╔╝╚██████╔╝██║  ██║██████╔╝███████╗ ╚████╔╝ 
 ╚═╝ ╚═════╝  ╚═════╝ ╚═╝  ╚═╝╚═════╝ ╚══════╝  ╚═══╝ 
```

Repositório dedicado aos exercícios e desafios práticos desenvolvidos durante as aulas de Java da **DIO (Digital Innovation One)**, com foco em boas práticas, lógica de programação e Orientação a Objetos.

---

## 🚀 Destaque: Seletor Dinâmico com Java Reflection

O ponto de entrada [`Main.java`](src/Main.java) coordena um menu dinâmico separado em componentes: [`ConsoleMenu.java`](src/ConsoleMenu.java) cuida da interação no console e [`ExerciseRunner.java`](src/ExerciseRunner.java) localiza e executa os exercícios usando **Java Reflection** (`Class.forName` e `Method.invoke`):
- Detecta automaticamente novas pastas de aulas (`aula1`, `aula2`, `aula3`, etc.) criadas dentro de `src/`.
- Lista dinamicamente os arquivos de exercício com o padrão `Exercicio*.java`.
- Executa o método `public static void main(String[] args)` da classe escolhida sem necessidade de `switch/case` manual ou imports estáticos.

---

## 📂 Estrutura do Projeto

```text
java-igor/
├── src/
│   ├── Main.java                 # Coordena o fluxo principal
│   ├── ConsoleMenu.java          # Exibe menus e lê as opções do console
│   ├── ExerciseRunner.java       # Localiza e executa os exercícios
│   │
│   ├── aula1/                    # Fundamentos & Lógica Básica
│   │   ├── Exercicio1Aula1.java  # Leitura com Scanner (Nome e Idade)
│   │   ├── Exercicio2Aula1.java  # Cálculo da área de um quadrado
│   │   ├── Exercicio3Aula1.java  # Cálculo da área de um retângulo
│   │   └── Exercicio4Aula1.java  # Cálculo da área de um quadrado
│   │
│   ├── aula2/                    # Estruturas de Controle & Repetição
│   │   ├── Exercicio1Aula2.java  # Gerador de tabuada (1 a 10) com for
│   │   ├── Exercicio2Aula2.java  # Cálculo de IMC e classificação
│   │   ├── Exercicio3Aula2.java  # Intervalo de pares e ímpares decrescente
│   │   └── Exercicio4Aula2.java  # Loop condicional com resto de divisão e continue
│   │
│   ├── aula3/                    # Programação Orientada a Objetos (POO)
│   │   ├── Exercicio1Aula3.java  # Conta Bancária com Cheque Especial & Taxas
│   │   ├── Exercicio2Aula3.java  # Simulador de Carro (marchas, limites, curvas)
│   │   └── Exercicio3Aula3.java  # Máquina de Banho Pet Shop (água, shampoo, limpeza)
│
│   ├── aula4/                    # Herança e Polimorfismo
│   │   ├── exercicio1/           # Ingressos de cinema
│   │   │   ├── Exercicio1Aula4.java
│   │   │   ├── Ingresso.java
│   │   │   ├── IngressoMeiaEntrada.java
│   │   │   └── IngressoFamilia.java
│   │   ├── exercicio2/           # Hierarquia de usuários
│   │   │   ├── Exercicio2Aula4.java
│   │   │   ├── Usuario.java
│   │   │   ├── Gerente.java
│   │   │   ├── Vendedor.java
│   │   │   └── Atendente.java
│   │   └── exercicio3/           # Relógios de diferentes formatos
│   │       ├── Exercicio3Aula4.java
│   │       ├── Relogio.java
│   │       ├── RelogioAmericano.java
│   │       └── RelogioBrasileiro.java
│
│   └── aula5/                    # Interfaces e Lambda
│       ├── exercicio1/           # Mensagens de marketing
│       │   ├── Exercicio1Aula5.java
│       │   ├── CampanhaMarketing.java
│       │   └── ServicoMensagem.java
│       ├── exercicio2/           # Tributos de produtos
│       │   ├── Exercicio2Aula5.java
│       │   ├── Produto.java
│       │   ├── CategoriaProduto.java
│       │   └── Tributavel.java
│       └── exercicio3/           # Áreas geométricas
│           ├── Exercicio3Aula5.java
│           ├── FormaGeometrica.java
│           ├── Quadrado.java
│           ├── Retangulo.java
│           └── Circulo.java
│
└── .gitignore
```

---

## 💡 Exercícios da Aula 3 em Detalhes

### 1. Conta Bancária com Cheque Especial (`Exercicio1Aula3.java`)
- **Regras:**
  - Cheque especial calculado na abertura da conta (R$ 50,00 se depósito $\le$ R$ 500,00; ou 50% do depósito se maior).
  - Saques e pagamentos utilizam o saldo próprio e, quando necessário, acionam o cheque especial.
  - Taxa de **20%** sobre o valor utilizado do cheque especial, cobrada automaticamente assim que um novo depósito é realizado.

### 2. Controle de Funções de um Carro (`Exercicio2Aula3.java`)
- **Regras:**
  - O carro inicia desligado, em ponto morto (marcha 0) e a 0 km/h.
  - Bloqueio de funções caso o carro esteja desligado.
  - 6 marchas sequenciais (não permite pular marchas).
  - Faixas de velocidades estritas por marcha (ex: 1ª marcha de 0 a 20 km/h, 2ª marcha de 21 a 40 km/h, etc.).
  - Condição de segurança: o carro só pode desligar parado (0 km/h) e em ponto morto, e só pode fazer curvas entre 1 km/h e 40 km/h.

### 3. Máquina de Banho Pet Shop (`Exercicio3Aula3.java`)
- **Regras:**
  - Capacidade máxima de 30L de água e 10L de shampoo (abastecimento de 2L por vez).
  - Cada banho consome 10L de água e 2L de shampoo.
  - Apenas 1 pet por vez.
  - Se um pet for retirado sem tomar banho, a máquina é considerada **suja** e exige higienização (3L água, 1L shampoo) antes de aceitar outro pet.

## Exercícios da Aula 4

Cada exercício da aula 4 fica em seu próprio subpackage (`aula4.exercicio1`, `aula4.exercicio2` e `aula4.exercicio3`), junto com suas classes de apoio. Os exemplos aplicam herança e polimorfismo em ingressos de cinema, usuários de um sistema e relógios com formatos de hora diferentes.

## Exercícios da Aula 5

Cada exercício da aula 5 fica em seu próprio subpackage (`aula5.exercicio1`, `aula5.exercicio2` e `aula5.exercicio3`), junto com suas classes e interfaces de apoio. Os exemplos usam interfaces funcionais para enviar mensagens, calcular impostos e obter áreas de figuras geométricas, com lambdas para compor os serviços e processar as formas.

---

## 🛠️ Como Executar

### Pré-requisitos
- **Java JDK 17+** (ou superior) instalado.

### Compilação e Execução via Terminal

1. **Compilar todos os arquivos:**
   ```bash
   javac -encoding UTF-8 -d bin src/Main.java src/ConsoleMenu.java src/ExerciseRunner.java src/aula1/*.java src/aula2/*.java src/aula3/*.java src/aula4/exercicio1/*.java src/aula4/exercicio2/*.java src/aula4/exercicio3/*.java src/aula5/exercicio1/*.java src/aula5/exercicio2/*.java src/aula5/exercicio3/*.java
   ```

2. **Executar o Menu Principal:**
   ```bash
   java -cp bin Main
   ```

Ou simplesmente abra o projeto no **VS Code** e clique em **Run** no arquivo [`src/Main.java`](src/Main.java).

---

## 👤 Autor

Desenvolvido por **[Igor Laurindo (Igorls34)](https://github.com/Igorls34)**.
