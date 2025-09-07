/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteca;


public class Libro {
    
    private String idLibro;
    private String titulo;
    private String autor;
    private boolean estado;

    public Libro() {
    }

    public Libro(String idLibro, String titulo, String autor, boolean estado) {
        this.idLibro = idLibro;
        this.titulo = titulo;
        this.autor = autor;
        this.estado = estado;
    }

    public String getIdLibro() {
        return idLibro;
    }

    public void setIdLibro(String idLibro) {
        this.idLibro = idLibro;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }
    
    public boolean revisarEstado() {
        return this.estado;
    }
    
    public boolean cambiarEstado() {
        
        if(estado) {
            estado = false;
        } else {
            estado = true;
        }
        
        return estado;
    }

    public String imprimir() {
        return "Libro{" + "idLibro=" + idLibro + ", titulo=" + titulo + ", autor=" + autor + ", isEstado=" + estado + '}';
    }
    
    
    
}
