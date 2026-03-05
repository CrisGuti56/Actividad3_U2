package Ejercicio3;

import java.util.Date;

public class MyApp {

    public static void main (String [] args) {
        // Creamos un vehiculo
        Vehiculo vehiculo1 = new Vehiculo(
                "Volvo",
                "FH16",
                20000,
                new Date()
        );

        // Creamos los viajes
        Viaje viaje1 = new Viaje(
                "Guadalajara",
                "Av. Central 123",
                new Date(),
                new Date(),
                "Electrodomésticos",
                15000
        );

        Viaje viaje2 = new Viaje(
                "Monterrey",
                "Calle Industria 456",
                new Date(),
                new Date(),
                "Material de construcción",
                20000
        );

        // Agregamos los viajes a su respectivo vehiculo
        vehiculo1.agregarViaje(viaje1);
        vehiculo1.agregarViaje(viaje2);

        // Imprimimos el vehiculo con sus respectivos viajes asignados
        System.out.println(vehiculo1);

        // Eliminar un viaje para ver como se refleja el funcionamiento del metodo eliminarViaje
        vehiculo1.eliminarViaje(viaje1);

        System.out.println("\n-->Después de cancelar un viaje<--\n");

        System.out.println(vehiculo1);
    }
}
