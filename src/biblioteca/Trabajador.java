/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteca;


public class Trabajador {
    
    private String idTrabajador;
    private String nombreCompleto;

    public Trabajador() {
    }

    public Trabajador(String idTrabajador, String nombreCompleto) {
        this.idTrabajador = idTrabajador;
        this.nombreCompleto = nombreCompleto;
    }

    public String getIdTrabajador() {
        return idTrabajador;
    }

    public void setIdTrabajador(String idTrabajador) {
        this.idTrabajador = idTrabajador;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }
    
    public void prestarLibro(Usuario usuario, Libro libro) {
        boolean libroEstado = libro.revisarEstado();
        boolean isLibroUsuario;
        
        if(usuario.getLibroPedido() == null) {
            isLibroUsuario = false;
        } else {
            isLibroUsuario = true;
        }
        
        if(libroEstado && !isLibroUsuario) {
            libro.cambiarEstado();
            usuario.setLibroPedido(libro);
        }
        
    }
    
    public void retornarLibro(Usuario usuario, Libro libro) {
        if(usuario.revisarPrestamo()) {
            if(usuario.getLibroPedido() == libro) {
                usuario.setLibroPedido(null);
                libro.cambiarEstado();
            }
        }
        
    }

    public String imprimir() {
        return "Trabajador{" + "idTrabajador=" + idTrabajador + ", nombreCompleto=" + nombreCompleto + '}';
    }
    
    
    
}
