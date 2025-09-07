/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteca;


public class Usuario {
    
    private String idUsuario;
    private String nombre;
    private Libro libroPedido;

    public Usuario() {
    }

    public Usuario(String idUsuario, String nombre, Libro libroPedido) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.libroPedido = libroPedido;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Libro getLibroPedido() {
        return libroPedido;
    }

    public void setLibroPedido(Libro libroPedido) {
        this.libroPedido = libroPedido;
    }
    
    public boolean revisarPrestamo() {
        
        return libroPedido != null;
    }

    public String imprimir() {
        return "Usuario{" + "idUsuario=" + idUsuario + ", nombre=" + nombre + ", libroPedido=" + libroPedido + '}';
    }
    
}
