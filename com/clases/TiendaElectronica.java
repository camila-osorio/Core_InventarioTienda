package com.clases;

import java.util.ArrayList;

public class TiendaElectronica {
    //Atributo
    private ArrayList<ProductoElectrodomestico> listaDeProductos = new ArrayList<ProductoElectrodomestico>();

    //Método agrega producto al inventario
    public void agregarProducto(ProductoElectrodomestico producto){
        listaDeProductos.add(producto);
    }

    //Método mostrar todos los productos
    public void mostrarProductos() {
        for (ProductoElectrodomestico producto : listaDeProductos) {
            producto.mostrarInformacion();
            System.out.println("-----------------------------");
        }
    }

    //Método buscar un producto por su nombre
    public ProductoElectrodomestico buscarProducto(String nombre) {
        for (ProductoElectrodomestico producto : listaDeProductos) {
            if (producto.getNombre().equalsIgnoreCase(nombre)) {
                return producto;
            }
        }
        return null;
    }

    //Método para realizar la venta
        public void realizarVenta(String nombre) {
        ProductoElectrodomestico producto = buscarProducto(nombre);
        if (producto != null) {
            if (producto.getCantidadDisponible() > 0) {
                producto.setCantidadDisponible(producto.getCantidadDisponible() - 1);  //reduce la cantidad disponible del producto vendido
                System.out.println("Venta realizada: " + nombre);
            } else {
                System.out.println("Producto agotado: " + nombre);
            }
        } else {
            System.out.println("Producto no encontrado: " + nombre);
        }
    }

}
