package main.java.com.robotpet.model;

public abstract class MascotaDecorator implements RobotPetInt {

    protected RobotPetInt mascota;

    public MascotaDecorator(RobotPetInt mascota) {
        this.mascota = mascota;
    }


    @Override
    public String descripcion(){
        return mascota.descripcion();
    }

    @Override
    public int poder(){
        return mascota.poder();
    }

    @Override 
    public int energia(){
        return mascota.energia();
    }
}
