package Proyecto_Libreria;
import java.util.ArrayList;
import java.util.List;
public class libreria {

        private String nombre;
        private List<categoria> listadecategorias;

        public libreria(String nombre) {
            this.nombre = nombre;
            this.listadecategorias = new ArrayList<>();
        }

        public void agregarCategoria(categoria categoria) {
            this.listadecategorias.add(categoria);
        }

        public void mostrarInventario() {
            System.out.println("======= Inventario de la Librería " + nombre + " =======");
            for (categoria categoria : listadecategorias) {
                System.out.println("--- Categoría: " + categoria.getNombre() + " ---");
                if (categoria.getProductos().isEmpty()) {
                    System.out.println("No hay productos en esta categoría.");
                } else {
                    for (InterfazProducto producto : categoria.getProductos()) {
                        producto.mostrarProducto();
                        System.out.println("------------------");
                    }
                }
            }
        }
    }

