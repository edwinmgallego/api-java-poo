/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.pokeapi;
import java.io.IOException;
import  servicios.PostService;
import  modelo.Post;
import  Interface.IDataFetcher;
import java.util.List;

/**
 *
 * @author cript
 */
public class PokeApi {

   public static void main(String[] args) {
        
        // Principio de Inversión de Dependencias:
        // Programamos contra una interfaz, no contra una implementación concreta.
        IDataFetcher<Post> servicioDePosts = new PostService();
        
        try {
            // --- Prueba 1: Obtener un solo Post ---
            System.out.println("Obteniendo Post con ID 1...");
            Post post = servicioDePosts.getById(1);
            System.out.println("TÍTULO: " + post.getTitle());

            System.out.println("---");
            
            // --- Prueba 2: Obtener todos los Posts ---
            System.out.println("Obteniendo todos los posts...");
            List<Post> listaDePosts = servicioDePosts.getAll();
            System.out.println("Total de posts recibidos: " + listaDePosts.size());
            System.out.println("Título del post 5: " + listaDePosts.get(4).getTitle());

        } catch (Exception e) {
            System.out.println("Error al comunicar con la API: " + e.getMessage());
            e.printStackTrace();
        }
    }
}