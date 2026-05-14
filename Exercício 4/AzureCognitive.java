import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class AzureCognitive {
    public static void main(String[] args) {
        String endpoint = "https://ia-fabricio-puc.cognitiveservices.azure.com/"; 
        // Se der 401 de novo, volte no portal e copie a "CHAVE 1" correta (costuma ter 32 caracteres)
        String key = "5ywDFjY3FbbqEwiLRIojiAR0nChjMe25f8gDLxHeEGVffI7QuFj2JQQJ99CEACYeBjFXJ3w3AAAaACOG8sgL";

        System.out.println("A enviar pedido para o Azure Cognitive Services...");

        String jsonBody = "{\"documents\": [{\"id\": \"1\", \"language\": \"pt\", \"text\": \"O professor vai me dar nota maxima neste trabalho!\"}]}";

        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                // Rota corrigida para bater perfeitamente com a estrutura do nosso JSON
                .uri(URI.create(endpoint + "text/analytics/v3.1/sentiment"))
                .header("Ocp-Apim-Subscription-Key", key)
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            
            System.out.println("Estado HTTP: " + response.statusCode());
            System.out.println("Resposta da IA: \n" + response.body());

        } catch (Exception e) {
            System.out.println("Erro ao conectar com o Azure: " + e.getMessage());
        }
    }
}
