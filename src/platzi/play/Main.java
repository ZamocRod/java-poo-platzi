package platzi.play;

import platzi.play.contenido.Pelicula;
import platzi.play.plataforma.Plataforma;
import platzi.play.plataforma.Usuario;
import platzi.play.util.ScannerUtils;

public class Main {
    public static final String NOMBRE_PLATAFORMA = "Platzi pley pley";
    public static final String VERSION = "1.0.0";
    public static void main(String[] args) {
        Plataforma plataforma = new Plataforma(NOMBRE_PLATAFORMA);
        System.out.println(NOMBRE_PLATAFORMA + " versión:" + VERSION);
        //Toma de datos

        String nombreUsuario = ScannerUtils.capturarTexto("Escribe el nombre del usuario:");
        String emailUsuario = ScannerUtils.capturarTexto("E-mail del usuario:");
        String nombre = ScannerUtils.capturarTexto("Escribe el nombre del contenido");
        String genero = ScannerUtils.capturarTexto("Escribe el genero del contenido");
        int duracion = ScannerUtils.capturarNumero("Escribe la duración del contenido");
        double calificicacion = ScannerUtils.capturarDouble("Escribe la calificación del contenido");

        //Inicialización de usuario y pelicula
        Usuario usuario = new Usuario(nombreUsuario, emailUsuario);
        Pelicula pelicula = new Pelicula(nombre ,duracion, genero, calificicacion);
        Pelicula pelicula1 = new Pelicula("IT" , 123 , "Comedia");
        plataforma.agregar(pelicula);
        plataforma.agregar(pelicula1);
        System.out.println("Número de elementos en la plataforma: " + plataforma.getContenido().size());
        plataforma.eliminar(pelicula);
        plataforma.mostrarTitulos();

        System.out.println("El usuario " + usuario.nombre + " se registró en la fecha:" + usuario.fechaRegistro);
        usuario.ver(pelicula);


    }
}
