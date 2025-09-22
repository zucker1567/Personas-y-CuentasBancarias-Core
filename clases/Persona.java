 package clases;

public class Persona {
    //Atributos
    private String nombre;
    private int edad;

    //Constructor
    public Persona(String nombre,int edad){
        //se asigna a los atributos con la palabra reservada "this."
        this.nombre = nombre;
        this.edad = edad;
    }

    //Getter para nombre
    public String getNombre(){
        return nombre;
    }

    //setter para nombre
    public void SetNombre(String nombre){
        this.nombre = nombre;
    }

    //Getter para nombre
    public int getEdad(){
        return edad;
    }

    //setter para nombre
    public void SetEdad(int edad){
        this.edad = edad;
    }

    //Metodo par mostrarr la información
    public void desplegarInformacion(){
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
    }
}