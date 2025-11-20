import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.util.Scanner;
import java.util.Arrays;
import java.util.List;

public class Principal {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        ConexaoApi conexao = new ConexaoApi();
        GeradorDeArquivo gerador = new GeradorDeArquivo();
        Gson gson = new GsonBuilder().create();

        System.out.println("=================================");
        System.out.println("   BUSCADOR DE GAMES BARATOS     ");
        System.out.println("=================================");
        System.out.println("Digite o nome do jogo (ex: Batman):");
        
        String busca = leitura.nextLine();

        try {
            String json = conexao.buscarProdutos(busca);
            
            // Converte JSON Array direto para Array de Produtos
            Produto[] listaProdutosArray = gson.fromJson(json, Produto[].class);
            
            // Transforma em Lista para facilitar o uso
            List<Produto> listaProdutos = Arrays.asList(listaProdutosArray);

            if (listaProdutos.isEmpty()) {
                System.out.println("Nenhum jogo encontrado com esse nome.");
                return;
            }

            System.out.println("\nTop resultados encontrados:");
            
            int total = Math.min(5, listaProdutos.size());
            
            for (int i = 0; i < total; i++) {
                Produto p = listaProdutos.get(i);
                System.out.println("- " + p.external() + " | $" + p.cheapest());
            }

            gerador.salvarCsv(busca, listaProdutos.subList(0, total));
            System.out.println("\nArquivo '" + busca + ".csv' gerado com sucesso!");

        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
            e.printStackTrace();
        }
    }
}