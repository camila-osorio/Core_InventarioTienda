import com.clases.ComputadoraPortatil;
import com.clases.ProductoElectrodomestico;
import com.clases.Televisor;
import com.clases.TiendaElectronica;

public class Aplicacion {
    public static void main(String[] args) {
        //Instancias
        TiendaElectronica tienda = new TiendaElectronica();

        Televisor tv1 = new Televisor("TV LG", 399990, 5, 55, "4K UHD");
        ComputadoraPortatil note1 = new ComputadoraPortatil("Notebook HP", 549990, 3, "HP", 16, "PAVILION");
        ProductoElectrodomestico refrigerador = new ProductoElectrodomestico("Refrigerador Samsung", 150990, 2);

        //Añade productos
        tienda.agregarProducto(tv1);
        tienda.agregarProducto(note1);
        tienda.agregarProducto(refrigerador);

        //Ventas
        tienda.realizarVenta("TV LG");
        tienda.realizarVenta("Notebook HP");
        tienda.realizarVenta("Refrigerador Samsung");
        tienda.realizarVenta("Refrigerador Samsung");
        tienda.realizarVenta("Refrigerador Samsung"); // agotado

        //Muestra productos disponibles
        System.out.println("Productos disponibles en inventario:");
        tienda.mostrarProductos();
    }


    
}
