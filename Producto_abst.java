package Proyecto_Libreria;

public abstract class Producto_abst implements InterfazProducto{

         protected String nombre;
        protected double precio;
        protected String codigo;
        protected String descripcion;

        public Producto_abst(String nombre, double precio, String codigo, String descripcion) {
            this.nombre = nombre;
            this.precio = precio;
            this.codigo = codigo;
            this.descripcion = descripcion;
        }

        @Override
        public String getNombre() {
            return nombre;
        }

        @Override
        public double getPrecio() {
            return precio;
        }

        @Override
        public String getCodigo() {
            return codigo;
        }

        @Override
        public String getDescripcion() {
            return descripcion;
        }

}
