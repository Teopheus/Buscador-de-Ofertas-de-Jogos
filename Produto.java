// Os nomes das variáveis DEVEM ser iguais ao do JSON da API
public record Produto(String external, String cheapest, String thumb) {
    
    // Método auxiliar para exibir bonito no Console
    @Override
    public String toString() {
        return "Jogo: " + external + " | Preço: $" + cheapest;
    }
}