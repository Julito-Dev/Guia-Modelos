package main.java.com.robotpet.model;

public class CanonLaser extends MascotaDecorator {

    public CanonLaser(RobotPetInt mascota) {
        super(mascota);
    }

    @Override
    public String descripcion() {
        String habilidad = "Canon Laser: agrega capacidad de ataque";
        String actual = super.descripcion();
        return actual.isEmpty() ? "- " + habilidad : actual + "\n- " + habilidad;
    }

    @Override
    public int poder() {
        return super.poder() + 50;
    }

    @Override
    public int energia() {
        return super.energia();
    }
}