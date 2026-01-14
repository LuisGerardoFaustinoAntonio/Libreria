package Proyecto_Libreria;

public class ProductoRevista extends Producto_abst {


        private int anioEdicion;

        public ProductoRevista(String nombre, double precio, String codigo, String descripcion, int anioEdicion) {
            super(nombre, precio, codigo, descripcion);
            this.anioEdicion = anioEdicion;
        }

        @Override
        public void mostrarProducto() {
            System.out.println("--- Revista ---");
            System.out.println("Nombre: " + nombre);
            System.out.println("Año de Edición: #" + anioEdicion);
            System.out.println("Precio: $" + precio);
            System.out.println("Código: " + codigo);
            System.out.println("Descripción: " + descripcion);
        }
    }


