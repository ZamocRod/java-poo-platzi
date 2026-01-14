package platzi.play.plataforma;

import platzi.play.contenido.Pelicula;

import java.time.LocalDateTime;

public class Usuario {
    public String nombre;
    public String apellido;
    public int edad;
    public String email;
    public LocalDateTime fechaRegistro;
    public void ver(Pelicula pelicula){
        System.out.println(nombre + " está viendo una pelicula ");
        pelicula.reproducir();
    }
}
