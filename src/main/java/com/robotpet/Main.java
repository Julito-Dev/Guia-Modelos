package main.java.com.robotpet;

import java.util.Scanner;
import main.java.com.robotpet.model.AlasHolograficas;
import main.java.com.robotpet.model.ArmaduraInteligente;
import main.java.com.robotpet.model.CanonLaser;
import main.java.com.robotpet.model.EscudoEnergia;
import main.java.com.robotpet.model.RoboPet;
import main.java.com.robotpet.model.RobotPetInt;

public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static RobotPetInt mascota;
    private static String nombreMascota;

    public static void main(String[] args) {
        int opcion;
        do {
            System.out.println("\n=== ROBOT PET ===");
            System.out.println("1. Crear mascota");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");
            opcion = leerEntero();

            switch (opcion) {
                case 1 -> crearMascota();
                case 0 -> System.out.println("Hasta luego!");
                default -> System.out.println("Opcion invalida.");
            }
        } while (opcion != 0);

        sc.close();
    }

    private static void crearMascota() {
        System.out.print("Nombre de la mascota: ");
        String nombre = sc.nextLine().trim();
        try {
            mascota = new RoboPet(nombre);
            nombreMascota = nombre;
            System.out.println("Mascota creada: " + nombre);
            menuMascota();
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void menuMascota() {
        int opcion;
        do {
            System.out.println("\n--- " + nombreMascota + " ---");
            System.out.println("1. Mostrar nombre");
            System.out.println("2. Mostrar poder");
            System.out.println("3. Mostrar descripcion (habilidades)");
            System.out.println("4. Mostrar caracteristicas");
            System.out.println("5. Agregar habilidad");
            System.out.println("0. Volver al menu principal");
            System.out.print("Opcion: ");
            opcion = leerEntero();

            switch (opcion) {
                case 1 -> System.out.println("Nombre: " + nombreMascota);
                case 2 -> System.out.println("Poder: " + mascota.poder());
                case 3 -> mostrarDescripcion();
                case 4 -> mostrarCaracteristicas();
                case 5 -> agregarHabilidad();
                case 0 -> System.out.println("Volviendo al menu principal...");
                default -> System.out.println("Opcion invalida.");
            }
        } while (opcion != 0);
    }

    private static void mostrarDescripcion() {
        String descripcion = mascota.descripcion();
        System.out.println("Descripcion:");
        System.out.println(descripcion.isEmpty() ? "Sin habilidades especiales." : descripcion);
    }

    private static void mostrarCaracteristicas() {
        String descripcion = mascota.descripcion();
        String habilidades = descripcion.isEmpty()
                ? "  Sin habilidades especiales."
                : "  " + descripcion.replace("\n", "\n  ");

        System.out.println("\n+-----------------------------+");
        System.out.println("|       CARACTERISTICAS       |");
        System.out.println("+-----------------------------+");
        System.out.println("  Nombre   : " + nombreMascota);
        System.out.println("  Poder    : " + mascota.poder());
        System.out.println("  Energia  : " + mascota.energia());
        System.out.println("  Habilidades:");
        System.out.println(habilidades);
        System.out.println("+-----------------------------+");
    }

    private static void agregarHabilidad() {
        System.out.println("\nHabilidades disponibles:");
        System.out.println("1. Alas Holograficas (+20 poder)");
        System.out.println("2. Armadura Inteligente (+30 Energia)");
        System.out.println("3. Cañon Laser (+50 poder)");
        System.out.println("4. Escudo de Energia (+15 Energia)");
        System.out.println("0. Volver");
        System.out.print("Opcion: ");
        int opcion = leerEntero();

        switch (opcion) {
            case 1 -> mascota = new AlasHolograficas(mascota);
            case 2 -> mascota = new ArmaduraInteligente(mascota);
            case 3 -> mascota = new CanonLaser(mascota);
            case 4 -> mascota = new EscudoEnergia(mascota);
            case 0 -> {
                return;
            }
            default -> {
                System.out.println("Opcion invalida.");
                return;
            }
        }
        System.out.println("Habilidad agregada. Poder actual: " + mascota.poder() + " | Energia actual: " + mascota.energia());
    }

    private static int leerEntero() {
        while (!sc.hasNextInt()) {
            System.out.print("Ingresa un numero valido: ");
            sc.next();
        }
        int valor = sc.nextInt();
        sc.nextLine();
        return valor;
    }
}