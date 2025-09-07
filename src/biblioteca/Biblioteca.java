/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package biblioteca;

/**
 *
 * @author mmagna
 */
public class Biblioteca {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Trabajador trabajador1 = new Trabajador();
        
        //System.out.println("trabajador1 " + trabajador1.getNombreCompleto());
        
        trabajador1.setIdTrabajador("1Juan");
        trabajador1.setNombreCompleto("Juanito Perez");
        
        
        //System.out.println(trabajador1.imprimir());
        
        /* otra cosa*/
        
        Trabajador trabajador2 = new Trabajador("1Jose", "Jose");
        
        Libro libro1 = new Libro("libro1", "Don quijote", "Miguel", true);
        Libro libro2 = new Libro("libro2", "Pedro Paramo", "Juan", true);
        
        Usuario usuario = new Usuario();
        
        usuario.setIdUsuario("usuario1");
        usuario.setNombre("Pepito");
        
        System.out.println("=== PRUEBA 1: Prestar libro1 ===");
        System.out.println("Estado inicial libro1: " + libro1.revisarEstado());
        System.out.println("Usuario tiene libro: " + usuario.revisarPrestamo());
        
        trabajador2.prestarLibro(usuario, libro1);
        
        System.out.println("Después del préstamo:");
        System.out.println("Estado libro1: " + libro1.revisarEstado());
        System.out.println("Usuario tiene libro: " + usuario.revisarPrestamo());
        
        System.out.println("\n=== PRUEBA 2: Devolver libro1 ===");
        trabajador2.retornarLibro(usuario, libro1);
        
        System.out.println("Después de devolver:");
        System.out.println("Estado libro1: " + libro1.revisarEstado());
        System.out.println("Usuario tiene libro: " + usuario.revisarPrestamo());
        
        System.out.println("\n=== PRUEBA 3: Prestar libro2 ===");
        System.out.println("Estado inicial libro2: " + libro2.revisarEstado());
        
        trabajador2.prestarLibro(usuario, libro2);
        
        System.out.println("Después del préstamo:");
        System.out.println("Estado libro2: " + libro2.revisarEstado());
        System.out.println("Usuario tiene libro: " + usuario.revisarPrestamo());
        
        System.out.println("\n=== PRUEBA 4: Casos negativos ===");
        System.out.println("Intentar prestar libro1 a usuario que ya tiene libro2:");
        trabajador2.prestarLibro(usuario, libro1);
        System.out.println("Estado libro1 (no debió cambiar): " + libro1.revisarEstado());
        
        System.out.println("\nIntentar devolver libro equivocado (libro1 en vez de libro2):");
        trabajador2.retornarLibro(usuario, libro1);
        System.out.println("Usuario sigue con libro: " + usuario.revisarPrestamo());
        System.out.println("Estado libro2 (no debió cambiar): " + libro2.revisarEstado());
        
        System.out.println("\nDevolver libro correcto (libro2):");
        trabajador2.retornarLibro(usuario, libro2);
        System.out.println("Estado final libro2: " + libro2.revisarEstado());
        System.out.println("Usuario tiene libro: " + usuario.revisarPrestamo());
        
    }
    
}
