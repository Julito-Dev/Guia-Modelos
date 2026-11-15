package main.java.com.robotpet.model;


public class RoboPet implements RobotPetInt{
    
    private String Nombre;
    private int Energia;
    private int Poder;


    public RoboPet(String nombre){
        
        if(nombre.isBlank() || nombre.trim()==null){
            throw new IllegalArgumentException("El nombre de tu mascota no puede estar vacio");
        }
        this.Nombre = nombre;
        this.Energia = Energia_inicial;
        this.Poder = Poder_inicial;
    }

    @Override 
    public String mostrarCaracteristicas(){
        return "Nombre: " + this.Nombre + ", Poder: " + this.Poder + ", Energia: " + this.Energia;
    }

    @Override 
    public String descripcion(){ // Entiendo que este metodo concatena el String que muestra la habilidad de la mascota (No una descripcion de ella)
        return "Mascota Robot base, sin habilidades.";
    }

    @Override 
    public int poder(){  // Este metodo si concatena el poder numerico
        return Poder;
    }
}
