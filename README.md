# 👾 Jogo da Velha em Java

Trabalho acadêmico desenvolvido para a disciplina de **Algoritmos e Programação: Estruturas Lineares**.

O projeto consiste na implementação de um **Jogo da Velha em Java**, utilizando conceitos estudados, como classes, objetos, arrays bidimensionais, entrada de dados pelo terminal e escrita de resultado em arquivo.


## 📄  Descrição

O programa permite que dois jogadores disputem partidas de Jogo da Velha pelo terminal.

No início da execução, são informados os nomes dos jogadores e o tamanho do tabuleiro. Durante a partida, os jogadores alternam suas jogadas utilizando os símbolos **X** e **O**.

O sistema valida as posições escolhidas, verifica automaticamente se houve vencedor e permite que os jogadores iniciem uma nova partida. Ao encerrar o programa, o resultado final é salvo em um arquivo chamado `resultado.txt`.


## ⚙️ Funcionalidades

- Cadastro do nome de dois jogadores
- Definição personalizada do tamanho do tabuleiro
- Criação e exibição do tabuleiro
- Alternância de turnos entre os jogadores
- Validação de jogadas inválidas
- Verificação de vencedor por linhas, colunas e diagonais
- Sistema de pontuação
- Opção de jogar novamente
- Escrita do resultado final em arquivo `.txt`


## 📂 Estrutura do Projeto

```bash
├── src/
│   └── JogoDaVelha/
│       ├── Principal.java # Classe Principal inicia e controla o jogo
│       ├── Jogador.java # Classe dos jogadores e pontuação
│       └── JogoDaVelha.java # Classe da lógica do tabuleiro
└── README.md # Documentação do projeto
```

## ▶️ Como compilar e executar

Para compilar o projeto, abra o terminal na pasta principal do projeto e execute:

```bash
javac -d bin src/JogoDaVelha/*.java
```

Depois, execute o programa com:

```bash
java -cp bin JogoDaVelha.Principal
```

## 💻 Exemplo de uso

Ao executar o programa, o sistema solicitará os nomes dos jogadores e o tamanho do tabuleiro:

```bash
Nome do Jogador 1:
Nome do Jogador 2:
Tamanho do tabuleiro:
```

Durante a partida, cada jogador deverá informar a linha e a coluna desejada:

```bash
Linha:
Coluna:
```

Ao final de cada partida, o programa perguntará se os jogadores desejam jogar novamente:

```bash
Desejam jogar novamente? (s/n):
```

Quando o programa for encerrado, o resultado será salvo no arquivo:

```bash
resultado.txt
```

## 📌 Algumas Observações

Este projeto foi desenvolvido com fins acadêmicos, com o objetivo de aplicar conceitos introdutórios de programação em Java.

## ✍️ Autor: [@kuhnartur](https://github.com/kuhnartur)