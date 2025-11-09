/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicios;

/**
 *
 * @author cript
 */
import Interface.IDataFetcher;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * Clase Abstracta que implementa la lógica COMÚN para consumir una API.
 * Implementa nuestra interfaz IDataFetcher.
 */
public abstract class BaseApiService<T> implements IDataFetcher<T> {

    // 1. LÓGICA COMPARTIDA (Concreta)
    
    // El cliente HTTP es compartido por todos los servicios hijos.
    // Es 'protected' para que los hijos puedan acceder si lo necesitaran.
    protected static final HttpClient httpClient = HttpClient.newBuilder()
            .version(HttpClient.Version.HTTP_2)
            .build();
    
    /**
     * Método auxiliar protegido. Hace la llamada GET y devuelve el JSON como String.
     * Esta lógica es idéntica para todos.
     */
    protected String getJsonString(String url) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .GET()
                .uri(URI.create(url))
                .header("Accept", "application/json")
                .build();
        
        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new IOException("Error HTTP: " + response.statusCode());
        }
        return response.body();
    }

    // 2. MÉTODOS DE LA INTERFAZ (Patrón Template Method)
    // Estos métodos son 'final' (opcional) porque definen el "algoritmo" o "plantilla".
    // Dependen de los métodos abstractos que los hijos deben implementar.

    @Override
    public T getById(String id) throws Exception {
        // 1. Obtiene la URL específica (método abstracto)
       String url = getBaseUrl() + id.toLowerCase().trim(); 
        
        // 2. Obtiene el JSON (método concreto)
        String jsonString = getJsonString(url);
     
        
        // 3. Parsea el String a JSONObject
        JSONObject jsonObject = new JSONObject(jsonString);
        
        // 4. Convierte el JSON al Modelo (método abstracto)
        return parseJsonToModel(jsonObject);
    }
    
    @Override
    public List<T> getAll() throws Exception {
        // 1. Obtiene la URL base (método abstracto)
        String url = getBaseUrl();
        
        // 2. Obtiene el JSON (método concreto)
        String jsonString = getJsonString(url);
        
        // 3. Parsea el String a JSONArray
        JSONArray jsonArray = new JSONArray(jsonString);
        
        // 4. Convierte el JSONArray a una Lista de Modelos (método abstracto)
        return parseJsonToList(jsonArray);
    }


    // 3. MÉTODOS ABSTRACTOS (La tarea para las clases hijas)
    // Las clases hijas (PostService, UserService) ESTÁN OBLIGADAS a implementar esto.
    
    /**
     * Debe devolver la URL base del endpoint.
     * Ejem: "https://jsonplaceholder.typicode.com/posts/"
     */
    protected abstract String getBaseUrl();
    
    /**
     * Debe saber cómo convertir un JSONObject a un objeto de tipo <T>.
     */
    protected abstract T parseJsonToModel(JSONObject json);
    
    /**
     * Debe saber cómo convertir un JSONArray a una List<T>.
     */
    protected abstract List<T> parseJsonToList(JSONArray json);
}
