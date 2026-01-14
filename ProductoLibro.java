package Proyecto_Libreria;

public class ProductoLibro extends Producto_abst {

        private String autor;

        public ProductoLibro(String nombre, double precio, String codigo, String descripcion, String autor) {
            super(nombre, precio, codigo, descripcion);
            this.autor = autor;
        }
        @Override
        public void mostrarProducto() {
            System.out.println("--- Libro ---");
            System.out.println("Nombre: " + nombre);
            System.out.println("Autor: " + autor);
            System.out.println("Precio: $" + precio);
            System.out.println("Código: " + codigo);
            System.out.println("Descripción: " + descripcion);
        }
    }


