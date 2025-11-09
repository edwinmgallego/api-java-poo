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
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * Implementación CONCRETA para manejar los "Posts".
 * Hereda toda la lógica de conexión de BaseApiService.
 */
public class PostService extends BaseApiService<Post> {

    // Implementamos los 3 métodos abstractos que nos obliga el padre

    @Override
    protected String getBaseUrl() {
        return "https://jsonplaceholder.typicode.com/posts/";
    }

    @Override
    protected Post parseJsonToModel(JSONObject json) {
        // Reutilizamos la lógica que ya tenías en el constructor de Post
        return new Post(json); 
    }

    @Override
    protected List<Post> parseJsonToList(JSONArray jsonArray) {
        List<Post> posts = new ArrayList<>();
        // Iteramos sobre el JSONArray
        for (int i = 0; i < jsonArray.length(); i++) {
            JSONObject jsonObject = jsonArray.getJSONObject(i);
            // Convertimos cada JSONObject a un Post y lo añadimos a la lista
            posts.add(parseJsonToModel(jsonObject));
        }
        return posts;
    }
}
