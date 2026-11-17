package main.java.com.robotpet.model;

public class EscudoEnergia extends MascotaDecorator {

    public EscudoEnergia(RobotPetInt mascota) {
        super(mascota);
    }

    @Override
    public String descripcion() {
        String habilidad = "Escudo de Energia: agrega defensa energetica";
        String actual = super.descripcion();
        return actual.isEmpty() ? "- " + habilidad : actual + "\n- " + habilidad;
    }

    @Override
    public int poder() {
        return super.poder();
    }

    @Override
    public int energia() {
        return super.energia() + 15;
    }
}