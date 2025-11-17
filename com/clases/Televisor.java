package com.clases;

public class Televisor extends ProductoElectrodomestico {
    //Atributos
    private int tamanoPantalla;
    private String resolucion;

    //Constructor
    public Televisor(String nombre, double precio, int cantidadDisponible, int tamanoPantalla, String resolucion) {
        super(nombre, precio, cantidadDisponible);      //Para sobreescribir método mostrarInformacion()
        this.tamanoPantalla = tamanoPantalla;
        this.resolucion = resolucion;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();       //Sobreescribe método mostrarInformacion()
        System.out.println("Tamano de pantalla: " + tamanoPantalla + " pulgadas, Resolucion: " + resolucion);
    }

}
