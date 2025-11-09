/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.pokeapi;
import java.io.IOException;
import  servicios.ApiService;
import  modelo.Post;

/**
 *
 * @author cript
 */
public class PokeApi {

   public static void main(String[] args) {
    ApiService apiService = new ApiService();
    try {
        Post post = apiService.getPost(5); // Sigue funcionando igual
        if (post != null) {
            System.out.println("¡Post recibido!");
            System.out.println("ID: " + post.getId());
            System.out.println("Título: " + post.getTitle());
        }
    } catch (IOException | InterruptedException e) {
        e.printStackTrace();
    }
}
}
