package Model;

public class Moto extends Vehiculos {
    private int cilindraje;
    private String tipoMoto;
    private String tipoMotor;


    public Moto(String marca, String modelo, int year, String color, String fabricante, int cilindraje, String tipoMoto, String tipoMotor) {
        super(marca, modelo, year, color, fabricante);
        this.cilindraje = cilindraje;
        this.tipoMoto = tipoMoto;
        this.tipoMotor = tipoMotor;
    }

    public void mostrarInformacion(){
        System.out.println("Es una moto de la marca: " + getMarca() + ", modelo: " + getModelo() + ", del año: " + getYear() + ", con un color: " + getColor() + ", de cilindraje: " + cilindraje + "cc, tipo de moto: " + tipoMoto + ", tipo de motor: " + tipoMotor + " y su fabricante es "  + getFabricante() );
    }
}
