package Model;

public class Bicicleta extends Vehiculos {
    private String tipo;
    private int numeroCambios;
    private String materialCuadro;




    public Bicicleta(String marca, String modelo, int year, String color, String fabricante, String tipo, int numeroCambios, String materialCuadro) {
        super(marca, modelo, year, color, fabricante);
        this.tipo = tipo;
        this.numeroCambios = numeroCambios;
        this.materialCuadro = materialCuadro;
    }

    public void mostrarInformacion(){
        System.out.println("Es una bicicleta de la marca: " + getMarca() + ", modelo: " + getModelo() + ", del año: " + getYear() + ", con un color: " + getColor() + ", de tipo: " + tipo + ", con " + numeroCambios + " cambios, con un cuadro de material: " + materialCuadro + " y su fabricante es "  + getFabricante() );
    }
}
