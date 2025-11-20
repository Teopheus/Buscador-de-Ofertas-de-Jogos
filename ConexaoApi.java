import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConexaoApi {

    public String buscarProdutos(String nomeProduto) throws IOException, InterruptedException {
        // Substitui espaço por %20
        String termoBusca = nomeProduto.replace(" ", "%20");
        
        // URL da CheapShark (Buscador de Ofertas de Jogos)
        String url = "https://www.cheapshark.com/api/1.0/games?title=" + termoBusca;

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .build();

        HttpResponse<String> response = client
                .send(request, HttpResponse.BodyHandlers.ofString());

        return response.body();
    }
}