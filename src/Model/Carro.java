package Model;

public class Carro extends Vehiculos {
    private String motor;
    private String transmision;


    public Carro(String marca, String modelo, int year, String color, String fabricante, String motor, String transmision) {
        super(marca, modelo, year, color, fabricante);
        this.motor = motor;
        this.transmision = transmision;
    }
    public String getMotor() {
        return motor;
    }
    public String getTransmision() {
        return transmision;
    }


    @Override
    public void mostrarInformacion() {
        System.out.println("Es un carro de la marca: " + getMarca() + ", modelo: " + getModelo() + ", del año: " + getYear() + ", con un color: " + getColor() + ", y un motor: " + getMotor()  + ", una transmision " + getTransmision()+ " y su fabricante es "  + getFabricante() );
    }
}
