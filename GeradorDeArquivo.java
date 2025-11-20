import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class GeradorDeArquivo {

    public void salvarCsv(String termo, List<Produto> produtos) throws IOException {
        FileWriter escrita = new FileWriter(termo + ".csv");
        
        escrita.write("Nome do Jogo;Preço (USD);Imagem\n");

        for (Produto p : produtos) {
            // external = Nome, cheapest = Preço
            escrita.write(p.external() + ";" + p.cheapest() + ";" + p.thumb() + "\n");
        }
        
        escrita.close();
    }
}