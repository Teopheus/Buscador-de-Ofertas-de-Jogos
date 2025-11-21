Buscador de Ofertas de Jogos (Java)

Aplicação Java que consulta a API pública da **CheapShark** para buscar os melhores preços de jogos em diversas lojas digitais (Steam, GreenManGaming, etc) e gera um relatório em CSV.

Este projeto foi desenvolvido para praticar o consumo de APIs REST, manipulação de listas JSON e geração de arquivos compatíveis com Excel.

## Funcionalidades

- **Busca Flexível:** O usuário digita o nome do jogo (ex: "Resident Evil", "Lego").
- **Integração API:** Conecta-se à API da CheapShark para buscar dados em tempo real.
- **Tratamento de Dados:** Filtra os resultados e seleciona as melhores ofertas.
- **Exportação CSV:** Gera automaticamente um arquivo `.csv` com Nome, Preço (em Dólar) e Link da Capa, pronto para ser aberto no Excel ou Google Sheets.

## Tecnologias

- **Java 17+** (HttpClient, Records, IO)
- **Gson** (Google) para processamento de JSON.
- **API CheapShark** (Integração externa).

## Como Rodar

Este projeto requer a biblioteca **Gson**. Certifique-se de que o arquivo `gson-2.10.1.jar` está na pasta raiz do projeto.

1. **Compile o código:**
   (Windows)
   ```bash
   javac -cp ".;gson-2.10.1.jar" *.java

   (Linux/Mac)

   javac -cp ".:gson-2.10.1.jar" *.java

2. Execute a aplicação: (Windows)
   java -cp ".;gson-2.10.1.jar" Principal

   (Linux/Mac)
   java -cp ".:gson-2.10.1.jar" Principal

3. Exemplo de Saída

   Digite o nome do jogo:
Batman

Top resultados encontrados:
- Batman: Arkham Asylum GOTY | $4.99
- Batman: Arkham City GOTY | $4.99
...

Arquivo 'Batman.csv' gerado com sucesso!
