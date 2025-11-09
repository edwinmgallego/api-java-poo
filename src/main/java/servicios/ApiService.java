/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicios;

/**
 *
 * @author cript
 */
// Importamos las clases de org.json
import org.json.JSONObject; 

import modelo.Post;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ApiService {

    // El cliente HTTP no cambia
    private static final HttpClient httpClient = HttpClient.newBuilder()
            .version(HttpClient.Version.HTTP_2)
            .build();

    // La URL base no cambia
    private static final String API_URL = "https://jsonplaceholder.typicode.com/posts/";

    // ¡Ya NO necesitamos el ObjectMapper de Jackson!
    
    public Post getPost(int id) throws IOException, InterruptedException {
        
        // 1. Construir la Petición (Request) - Idéntico
        HttpRequest request = HttpRequest.newBuilder()
                .GET()
                .uri(URI.create(API_URL + id))
                .header("Accept", "application/json")
                .build();

        // 2. Enviar la Petición (Response) - Idéntico
        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        // 3. Verificar el código de estado - Idéntico
        if (response.statusCode() != 200) {
            System.out.println("Error: Código de respuesta " + response.statusCode());
            return null;
        }

        // 4. Mapeo Manual (¡Aquí está el cambio!)
        
        // a. Obtenemos el cuerpo de la respuesta como un String
        String jsonString = response.body();

        // b. Creamos un JSONObject a partir del String
        JSONObject jsonObject = new JSONObject(jsonString);

        // c. Usamos nuestro nuevo constructor para crear el Post
        // La lógica de mapeo está encapsulada en la clase Post
        Post post = new Post(jsonObject);
        
        return post;
    }
}
