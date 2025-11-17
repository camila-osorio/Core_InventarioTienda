package com.clases;

public class ComputadoraPortatil extends ProductoElectrodomestico {
    //Atributos
    private String marca;
    private int memoriaRAM;
    private String numeroSerie;
 
    //Constructor
    public ComputadoraPortatil(String nombre, double precio, int cantidadDisponible, String marca, int memoriaRAM, String numeroSerie) {
        super(nombre, precio, cantidadDisponible);   //Para sobreescribr método mostrarInformacion()
        this.marca = marca;
        this.memoriaRAM = memoriaRAM;
        this.numeroSerie = numeroSerie;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();     //sobreescribe método mostrarInformacion()
        System.out.println("Marca: " + marca + ", RAM: " + memoriaRAM + "GB, Numero de Serie: " + numeroSerie);
    }
}
