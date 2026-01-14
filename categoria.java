package Proyecto_Libreria;
import java.util.ArrayList;
import java.util.List;

public class categoria {

    private String nombre;
    private List<InterfazProducto> productos;

    public categoria(String nombre) {
        this.nombre = nombre;
        this.productos = new ArrayList<>();
    }

    public void agregarProducto(InterfazProducto producto) {
        this.productos.add(producto);
    }

    public String getNombre() {
        return nombre;
    }

    public List<InterfazProducto> getProductos() {
        return productos;
    }
}