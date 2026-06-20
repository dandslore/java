import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

public class GerenciadorDeColecoes {

    public static void main(String[] args) {
        GerenciadorDeColecoes gerenciador = new GerenciadorDeColecoes();
        gerenciador.processarColecoes();
    }

 
    public void processarColecoes() {
        Set<Character> conjunto = new LinkedHashSet<>();
        Map<Character, Integer> mapa = new LinkedHashMap<>();


        for (int i = 0; i < 10; i++) {
            conjunto.add((char) ('A' + i));
        }
        conjunto.add(null);


        for (int i = 0; i < 10; i++) {
            mapa.put((char) ('A' + i), i);
        }

     
        try {
            for (Character item : conjunto) {

                System.out.println("Valor do item: " + item.toString());
            }
        } catch (NullPointerException e) {
            System.out.println("Exceção NullPointerException capturada!");
            writeFile("erro.txt");
        }
    }

    public void writeFile(String nomeArquivo) {

        try (FileWriter fileWriter = new FileWriter(nomeArquivo);
             BufferedWriter bufferedWriter = new BufferedWriter(fileWriter)) {
            
            bufferedWriter.write("Erro ao percorrer coleção!");
            System.out.println("Texto escrito com sucesso no arquivo: " + nomeArquivo);
            
        } catch (IOException e) {
            System.out.println("Ocorreu um erro ao tentar manipular o arquivo.");
            e.printStackTrace();
        }
    }
}