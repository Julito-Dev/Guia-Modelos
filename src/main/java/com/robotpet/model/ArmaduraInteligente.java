package main.java.com.robotpet.model;

public class ArmaduraInteligente extends MascotaDecorator {

    public ArmaduraInteligente(RobotPetInt mascota) {
        super(mascota);
    }

    @Override
    public String descripcion(){
        String habilidad = "Armadura Inteligente: aumenta la defensa";
        String actual = super.descripcion();
        return actual.isEmpty() ? "- " + habilidad : actual + "\n- " + habilidad;
    }

    @Override
    public int poder(){
        return super.poder();
    }

    @Override 
    public int energia(){
        return super.energia() + 30;
    }
}
