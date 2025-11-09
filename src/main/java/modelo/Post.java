/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author cript
 */
// Paquete: com.tuproyecto.modelos


import org.json.JSONObject;

public class Post {

    // Siguen siendo privados
    private int userId;
    private int id;
    private String title;
    private String body;

    /**
     * Constructor que recibe un objeto JSON y "mapea"
     * manualmente los campos a los atributos de la clase.
     */
    public Post(JSONObject json) {
        // Usamos los métodos getInt, getString, etc.
        // Es importante que los nombres ("keys") coincidan con el JSON
        this.userId = json.getInt("userId");
        this.id = json.getInt("id");
        this.title = json.getString("title");
        this.body = json.getString("body");
        
        // Opcional: Manejar campos que podrían no venir
        // if (json.has("title")) {
        //    this.title = json.getString("title");
        // }
    }

    // Getters (siguen siendo útiles para que otras clases lean los datos)
    public int getUserId() { return userId; }
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getBody() { return body; }

    @Override
    public String toString() {
        return "Post{" +
                "id=" + id +
                ", title='" + title + '\'' +
                '}';
    }
}
