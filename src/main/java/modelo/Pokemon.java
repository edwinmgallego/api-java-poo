/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author cript
 */
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public class Pokemon {

    private int id;
    private String name;
    private int height;
    private int weight;
    private String spriteUrl; // La URL de la imagen
    private List<String> types;
    private List<String> abilities;
    private int totalStats; // <-- AÑADE ESTA LÍNEA

    // Constructor que recibe el JSON
    public Pokemon(JSONObject json) {
        // 1. Datos simples (directos)
        this.id = json.getInt("id");
        this.name = json.getString("name");
        this.height = json.getInt("height");
        this.weight = json.getInt("weight");

        // 2. Datos anidados (Objeto dentro de Objeto)
        // Navegamos: sprites -> other -> official-artwork -> front_default
        this.spriteUrl = json.getJSONObject("sprites")
                             .getJSONObject("other")
                             .getJSONObject("official-artwork")
                             .getString("front_default");

        // 3. Datos en Array (Tipos)
        this.types = new ArrayList<>();
        JSONArray typesArray = json.getJSONArray("types");
        for (int i = 0; i < typesArray.length(); i++) {
            JSONObject typeSlot = typesArray.getJSONObject(i);
            String typeName = typeSlot.getJSONObject("type").getString("name");
            this.types.add(typeName);
        }
        
        // 4. Datos en Array (Habilidades)
        this.abilities = new ArrayList<>();
        JSONArray abilitiesArray = json.getJSONArray("abilities");
        for (int i = 0; i < abilitiesArray.length(); i++) {
            JSONObject abilitySlot = abilitiesArray.getJSONObject(i);
            String abilityName = abilitySlot.getJSONObject("ability").getString("name");
            this.abilities.add(abilityName);
        }
        // 5. Datos en Array (Estadísticas) y sumarlas <-- AÑADE ESTE BLOQUE
    this.totalStats = 0;
    JSONArray statsArray = json.getJSONArray("stats");
    for (int i = 0; i < statsArray.length(); i++) {
        JSONObject statObject = statsArray.getJSONObject(i);
        this.totalStats += statObject.getInt("base_stat");
    }
        
    }

    // Getters para acceder a los datos
    public int getId() { return id; }
    public String getName() { return name; }
    public int getHeight() { return height; }
    public int getWeight() { return weight; }
    public String getSpriteUrl() { return spriteUrl; }
    public List<String> getTypes() { return types; }
    public List<String> getAbilities() { return abilities; }
    // ...
     
    public int getTotalStats() { return totalStats; } // <-- AÑADE ESTA LÍNEA

    // Un toString para imprimirlo fácil
    @Override
    public String toString() {
        return "Pokemon #" + id + ": " + name + " (Tipo: " + types + ")";
    }
}
