package Proyecto_Libreria;

public class Main {
    public static void main(String[] args) {

        ProductoLibro libro1 = new ProductoLibro("Rebelion en la Granja", 270, "Lib01", "Novela de realismo politico", "George Owell");
        ProductoLibro libro2 = new ProductoLibro("Comedias", 350, "Lib02", "Basada en Obras literarias", "William Shakspeare");
        ProductoLibro libro3 = new ProductoLibro("Fahrentheit 451", 450.25, "lib03", "Futuro sin Libros", "Ray Bradbury");


        categoria categoriaComedia = new categoria("Comedia");
        categoria categoriaFiccion = new categoria("Ciencia y Ficcion ");


        categoriaComedia.agregarProducto(libro1);
        categoriaComedia.agregarProducto(libro2);
        categoriaFiccion.agregarProducto(libro3);

        libreria miLibreria = new libreria("PORRUA DE MEXICO");
        miLibreria.agregarCategoria(categoriaComedia);
        miLibreria.agregarCategoria(categoriaFiccion);


        InventarioG<InterfazProducto> inventarioGeneral = new InventarioG<>();
        inventarioGeneral.agregarItem(libro1);
        inventarioGeneral.agregarItem(libro2);
        inventarioGeneral.agregarItem(libro3);

        inventarioGeneral.mostrarInventario();

    }
}


