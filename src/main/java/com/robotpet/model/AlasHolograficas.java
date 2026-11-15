package main.java.com.robotpet.model;

public class AlasHolograficas extends MascotaDecorator {

    public AlasHolograficas(RobotPetInt mascota) {
        super(mascota);
    }

    @Override
    public String descripcion(){
        String habilidad = "Alas Holograficas: agrega la capacidad de vuelo";
        String actual = super.descripcion();
        return actual.isEmpty() ? "- " + habilidad : actual + "\n- " + habilidad;
    }

    @Override
    public int poder(){
        return super.poder() + 20;
    }

    @Override 
    public int energia(){
        return super.energia();
    }
}
