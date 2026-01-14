package Proyecto_Libreria;

import java.util.ArrayList;
import java.util.List;

public class InventarioG <T extends InterfazProducto> {

        private List<T> items;

        public InventarioG() {
            this.items = new ArrayList<>();
        }

        public void agregarItem(T item) {
            items.add(item);
        }

        public List<T> getItems() {
            return items;
        }

        public void mostrarInventario() {
            if (items.isEmpty()) {
                System.out.println("No hay nada en el inventario");
            } else {
                System.out.println("Inventario Total de Productos Existentes");
                for (T item : items) {
                    item.mostrarProducto();
                    System.out.println("----------------------------------");
                }
            }
        }
    }


