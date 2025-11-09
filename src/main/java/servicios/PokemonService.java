/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicios;

/**
 *
 * @author cript
 */
import modelo.Pokemon;

import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * Implementación concreta para Pokémon.
 * Hereda de BaseApiService y usa el modelo Pokemon.
 */
public class PokemonService extends BaseApiService<Pokemon> {

    @Override
    protected String getBaseUrl() {
        // La URL base para el endpoint de "pokemon"
        return "https://pokeapi.co/api/v2/pokemon/";
    }

    @Override
    protected Pokemon parseJsonToModel(JSONObject json) {
        // Simplemente creamos un nuevo Pokemon con el JSON
        // La clase Pokemon se encarga de todo el parseo complejo.
        return new Pokemon(json);
    }

    // --- ¡ADVERTENCIA IMPORTANTE SOBRE getAll()! ---
    // El método "getAll()" de la PokeAPI es complejo,
    // devuelve un objeto con "count", "next" y "results",
    // no una lista simple como la API de Posts.
    //
    // Por lo tanto, el método getAll() heredado de BaseApiService fallará.
    // Para esta lección, lo mejor es lanzarle una excepción
    // y explicarle a tus estudiantes que requiere lógica customizada.
    
    @Override
    public List<Pokemon> getAll() throws Exception {
        throw new UnsupportedOperationException(
            "El método getAll() de PokeAPI es paginado y no devuelve un array simple. " +
            "Se necesita una implementación personalizada."
        );
    }
    
    @Override
    protected List<Pokemon> parseJsonToList(JSONArray json) {
        // Este método no se usará si getAll() lanza una excepción,
        // pero debemos implementarlo por el contrato abstracto.
        throw new UnsupportedOperationException("No soportado.");
    }
}
