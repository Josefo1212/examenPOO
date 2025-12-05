package Model;

public abstract class Vehiculos {
    private String marca;
    private String modelo;
    private int year;
    private String color;
    private String fabricante;

    public Vehiculos(String marca, String modelo, int year, String color, String fabricante) {
        this.marca = marca;
        this.modelo = modelo;
        this.year = year;
        this.color = color;
        this.fabricante = fabricante;
    }

    public String getMarca() {
        return marca;
    }
    public String getModelo() {
        return modelo;
    }
    public int getYear() {
        return year;
    }

    public String getColor() {
        return color;
    }
    public String getFabricante() {
        return fabricante;
    }
    public abstract void mostrarInformacion();

}
