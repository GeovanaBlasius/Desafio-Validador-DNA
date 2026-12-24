# Desafio · Validador de DNA

Programa em Java que lê fitas de DNA de um arquivo de texto, valida cada fita e grava a fita complementar.

![Java](https://img.shields.io/badge/Java-17%2B-orange)

## Contexto

Desafio da disciplina **Programação Orientada a Objetos I** (Ciência da Computação, IFC Campus Rio do Sul). O projeto do IntelliJ se chama `DesafioDia19`.

## Como funciona

- Lê o arquivo de entrada, uma fita por linha (por padrão `src/dna-9.txt`; há 10 arquivos, `dna-0.txt` a `dna-9.txt`)
- Cada linha é convertida para maiúsculas e validada: só **A**, **T**, **C** e **G** são aceitas
- Grava em `src/resultado.txt`, para cada linha, a fita complementar (A↔T, C↔G) ou `FITA INVÁLIDA`
- Mostra no console o total de fitas, quantas são válidas e inválidas e o número das linhas inválidas

## Pré-requisitos

- JDK 17 ou superior (testado com JDK 21)

## Como rodar

Os caminhos são relativos à **raiz do repositório**, então rode a partir dela:

```bash
javac -encoding UTF-8 -d out src/Main.java
java -cp out Main
```

Para testar outro arquivo, troque o valor de `entrada` no `Main` (por exemplo `"src/dna-0.txt"`).

## Estrutura

```
.
└── src/
    ├── Main.java
    ├── dna-0.txt ... dna-9.txt   # entradas (~1 MB cada)
    └── resultado.txt             # saída da última execução
```

## Status e próximos passos

Concluído. Ideias:

- Receber o arquivo de entrada e de saída por argumento (`args`) em vez de editar o código
- Mover os `.txt` para uma pasta `dados/` separada do código
- Separar `validar`/`complementar` em métodos e testar com JUnit

## Autoria

Desenvolvido por [Geovana Blasius](https://github.com/GeovanaBlasius) · Ciência da Computação, IFC Campus Rio do Sul
