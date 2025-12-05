package Controller;

import Model.Bicicleta;
import Model.Carro;
import Model.Moto;
import Model.Vehiculos;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;

public class VehiculoController {

    private final List<Vehiculos> vehiculos = new ArrayList<>();

    public List<Vehiculos> getVehiculos() {
        return vehiculos;
    }

    //SE USA EL FACTORY METHOD PARA CREAR LOS VEHICULOS
    public Moto crearMoto(String marca, String modelo, int year, String color, String fabricante,
                          int cilindraje, String tipoMoto, String tipoMotor) {
        Moto moto = new Moto(marca, modelo, year, color, fabricante, cilindraje, tipoMoto, tipoMotor);
        vehiculos.add(moto);
        return moto;
    }

    public Bicicleta crearBicicleta(String marca, String modelo, int year, String color, String fabricante,
                                    String tipo, int numeroCambios, String materialCuadro) {
        Bicicleta bici = new Bicicleta(marca, modelo, year, color, fabricante, tipo, numeroCambios, materialCuadro);
        vehiculos.add(bici);
        return bici;
    }

    public Carro crearCarro(String marca, String modelo, int year, String color, String fabricante,
                            String motor, String transmision) {
        Carro carro = new Carro(marca, modelo, year, color, fabricante, motor, transmision);
        vehiculos.add(carro);
        return carro;
    }

    /**
     * Devuelve la descripción de un vehículo usando su método mostrarInformacion(),
     * capturando lo que imprime en consola.
     */
    public String obtenerDescripcion(Vehiculos vehiculo) {
        if (vehiculo == null) {
            return "";
        }
        PrintStream consolaOriginal = System.out;
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream ps = new PrintStream(baos);

        try {
            System.setOut(ps);
            vehiculo.mostrarInformacion();
        } finally {
            System.setOut(consolaOriginal);
        }

        return baos.toString();
    }
}
