package platzi.play.contenido;

import java.time.LocalDate;

public class Pelicula {
    private String titulo;
    private String descripcion;
    private int duracion;
    private String genero;
    private LocalDate fechaEstreno;
    private double calificacion;
    private boolean disponbile;

    public Pelicula(String titulo, int duracion, String genero){
        this.titulo = titulo;
        this.duracion = duracion;
        this.genero = genero;
        this.fechaEstreno = LocalDate.now();
        this.disponbile = true;
    }

    public Pelicula(String titulo, int duracion, String genero, double calificacion) {
        this(titulo, duracion, genero);
        this.calificar(calificacion);
    }

    public void reproducir(){
        System.out.println("Pelicula reproduciendo: " + titulo);
    }
    public String obtenerFichaTecnica(){
        return titulo + " (" + fechaEstreno.getYear() + "/" + fechaEstreno.getMonth() + "/" + fechaEstreno.getDayOfMonth() + " ) \n" +
                "Género: " + genero + "\n" +
                "Calificación " + calificacion + "/5" + "\n";
    }
    public void calificar (double calificacion){
        if(calificacion >= 0 && calificacion <= 5){
            this.calificacion = calificacion;
        }
    }
    public boolean esPopular(){
        return calificacion >=4;
    }

    public String getTitulo() {
        return titulo;
    }

    public LocalDate getFechaEstreno() {
        return fechaEstreno;
    }

    public void setFechaEstreno(LocalDate fechaEstreno) {
        this.fechaEstreno = fechaEstreno;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public boolean isDisponbile() {
        return disponbile;
    }

    public void setDisponbile(boolean disponbile) {
        this.disponbile = disponbile;
    }
}
