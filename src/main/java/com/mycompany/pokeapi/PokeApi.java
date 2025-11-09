/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.pokeapi;
import java.io.IOException;
import  servicios.PostService;
import  modelo.Post;
import  Interface.IDataFetcher;
import java.util.List;
import modelo.Pokemon;
import servicios.PokemonService;

/**
 *
 * @author cript
 */public class PokeApi {

    public static void main(String[] args) {
        
        // 1. Usamos la Interfaz, pero creamos una instancia de PokemonService
        IDataFetcher<Pokemon> pokeServicio = new PokemonService();
        
        try {
            // --- Prueba 1: Obtener a Ditto (ID 132) ---
            System.out.println("Buscando a Ditto (ID 132)...");
            Pokemon ditto = pokeServicio.getById(132);
            
            System.out.println("¡Encontrado!");
            System.out.println("Nombre: " + ditto.getName());
            System.out.println("Altura: " + ditto.getHeight());
            System.out.println("Tipos: " + ditto.getTypes());
            System.out.println("Habilidades: " + ditto.getAbilities());
            System.out.println("URL de Imagen: " + ditto.getSpriteUrl());
            System.out.println(ditto.toString()); // Imprime el resumen

            System.out.println("------------------------------------");
            
            // --- Prueba 2: Obtener a Pikachu (ID 25) ---
            System.out.println("Buscando a Pikachu (ID 25)...");
            Pokemon pikachu = pokeServicio.getById(25);
            
            System.out.println("¡Encontrado!");
            System.out.println("Nombre: " + pikachu.getName());
            System.out.println("Tipos: " + pikachu.getTypes());
            System.out.println("Habilidades: " + pikachu.getAbilities());
            System.out.println(pikachu.toString());
            
        } catch (Exception e) {
            System.out.println("Ocurrió un error: " + e.getMessage());
            e.printStackTrace();
        }
        
        // --- Prueba 3: Probar el método getAll() (que fallará) ---
        try {
            System.out.println("------------------------------------");
            System.out.println("Intentando obtener todos...");
            pokeServicio.getAll();
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }
}