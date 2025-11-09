/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Interface;

/**
 *
 * @author cript
 */
/**
 * Interfaz genérica para cualquier clase que obtenga datos.
 * <T> representa el tipo de modelo que se va a manejar (ej. Post, User).
 */
import java.util.List;
public interface IDataFetcher<T> {
    
    // Contrato: Toda clase que implemente esto DEBE tener estos métodos.
    
    /**
     * Obtiene un solo objeto por su ID.
     */
    T getById(String  id) throws Exception; // Usamos Exception para agrupar IO/Interrupted
    
    /**
     * Obtiene una lista de todos los objetos.
     */
    List<T> getAll() throws Exception;
    
    // Podríamos agregar más métodos como create(T object), update(int id, T object), etc.
}
