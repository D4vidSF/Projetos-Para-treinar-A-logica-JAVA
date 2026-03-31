package Endereco;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsumidorDeAPI {
    public static void main(String[] args) {
        // 1. O CEP que queremos consultar (pode ser o CEP da sede da empresa, por exemplo)
        String cep = "30575355";
        String urlApi = "https://viacep.com.br/ws/" + cep + "/json/";

        try {
            // 2. Criando o "Navegador" (Cliente)
            HttpClient cliente = HttpClient.newHttpClient();

            // 3. Montando o Pedido (Requisição GET)
            HttpRequest requisicao = HttpRequest.newBuilder()
                    .uri(URI.create(urlApi))
                    .GET() // Dizemos que queremos BUSCAR uma informação
                    .build();

            System.out.println("Consultando a API do ViaCEP...");

            // 4. Enviando o pedido e guardando a Resposta
            // O "BodyHandlers.ofString()" diz para o Java transformar a resposta em um texto (String)
            HttpResponse<String> resposta = cliente.send(requisicao, HttpResponse.BodyHandlers.ofString());

            // 5. Imprimindo o resultado no console!
            System.out.println("Status da requisição: " + resposta.statusCode()); // 200 significa OK!
            System.out.println("Dados recebidos (JSON):");
            System.out.println(resposta.body());

        } catch (Exception e) {
            System.out.println("Ops! Aconteceu um erro ao consumir a API: " + e.getMessage());
        }
    }
}
