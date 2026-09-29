# Desafio · Validador de DNA

Programa em Java que lê fitas de DNA de arquivos de texto, valida cada fita e gera a fita complementar.

**Disciplina:** Programação Orientada a Objetos I · desafio  
**Tecnologias:** Java

## Como funciona

- Lê um arquivo de entrada (`src/dna-0.txt` a `src/dna-9.txt`), uma fita por linha
- Valida as bases: só **A**, **T**, **C** e **G** são aceitas
- Para fitas válidas, gera a complementar (A↔T, C↔G)
- Grava em `src/resultado.txt` o total de fitas, quantas são válidas e inválidas e em quais linhas

## Como executar

Rode `src/Main.java` a partir da raiz do projeto. Para testar outro arquivo, troque o valor de `entrada` no `Main`.

---

Desenvolvido por [Geovana Blasius](https://github.com/GeovanaBlasius) · Ciência da Computação, IFC Campus Rio do Sul
