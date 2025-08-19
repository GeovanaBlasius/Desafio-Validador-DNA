import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        String entrada = "src/dna-9.txt";
        String saida   = "src/resultado.txt";

        int total = 0;
        int validas = 0;
        int invalidas = 0;
        List<Integer> linhasInvalidas = new ArrayList<>();
        List<Integer> linhasValidas = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(entrada));
             BufferedWriter bw = new BufferedWriter(new FileWriter(saida))) {
            String fita;
            int numeroLinha = 0;

            while ((fita = br.readLine()) != null) {
                numeroLinha++;
                total++;
                fita = fita.trim().toUpperCase();

                boolean valida = true;
                StringBuilder comp = new StringBuilder();

                for (int i = 0; i < fita.length(); i++) {
                    char base = fita.charAt(i);
                    switch (base) {
                        case 'A': comp.append('T'); break;
                        case 'T': comp.append('A'); break;
                        case 'C': comp.append('G'); break;
                        case 'G': comp.append('C'); break;
                        default:
                            valida = false;
                            break;
                    }
                    if (!valida) break;
                }
                if (valida) {
                    validas++;
                    linhasValidas.add(numeroLinha);
                    bw.write("Linha " + numeroLinha + ": " + comp.toString());
                    bw.newLine();
                } else {
                    invalidas++;
                    linhasInvalidas.add(numeroLinha);
                    bw.write("Linha " + numeroLinha + ": FITA INVÁLIDA");
                    bw.newLine();
                }
            }
        } catch (IOException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        System.out.println("Total de fitas: " + total);
        System.out.println("Fitas válidas: " + validas);
        System.out.println("Fitas inválidas: " + invalidas);

        if (!linhasInvalidas.isEmpty()) {
            System.out.println("Linhas inválidas: " + linhasInvalidas);
        } else {
            System.out.println("Nenhuma linha inválida encontrada.");
        }
    }
}