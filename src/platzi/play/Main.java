package platzi.play;

import platzi.play.contenido.Pelicula;
import platzi.play.plataforma.Usuario;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Platzi play");

        Pelicula pelicula = new Pelicula();
        Usuario usuario = new Usuario();


        pelicula.titulo = "El señor color noche";
        pelicula.fechaEstreno = LocalDate.of(1969, 1, 1);
        pelicula.genero = "Crimenes";
        pelicula.calificar(4.49);
        pelicula.duracion = 120;

        long duracionLong = pelicula.duracion;
        int calificacionInt = (int) pelicula.calificacion;
        long numeroDePremiosLong = Long.parseLong("3222");

        System.out.println("Calificación " +  calificacionInt + "\n");
        System.out.println("Duracion: " + duracionLong + "\n");
        System.out.println("Premios " + numeroDePremiosLong + "\n");
        System.out.println(pelicula.obtenerFichaTecnica());

        usuario.nombre = "uan";
        //usuario.fechaRegistro = LocalDateTime.now();
        usuario.fechaRegistro = LocalDateTime.of(2019, 12, 31, 14, 23 , 52, 3);
        System.out.println("El usuario " + usuario.nombre + " se registró en la fecha:" + usuario.fechaRegistro);
        usuario.ver(pelicula);
        /*System.out.println("Como la cuarta vez aprendiendo Java, Platzi plei");
        Scanner scanner = new Scanner(System.in);
        System.out.println("¿Como se perro mi llama?");
        String nombre = scanner.nextLine();
        System.out.println("El nombre del llama se perro " + nombre);
        System.out.println("Y que tan cucho es?");
        int edad = scanner.nextInt();
        System.out.println("El edad de mi perrito es " + edad);
        System.out.println(nombre + " puede ver contenido +" + edad);
        System.out.println("CUÁNTO ES 2*2?????");
        int respuesta = scanner.nextInt();
        if(respuesta == 4){
            System.out.println("Uy todo bien todo bien");
        }
        System.out.println("No salio muy listo mi perro");*/

    }
}
