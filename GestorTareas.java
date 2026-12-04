import java.util.ArrayList;
public class GestorTareas {

    private ArrayList<String> tareas = new ArrayList<>();
  /**
   * Añade una nueva tarea al final de la lista de tareas pendientes
   * y muestra un mensaje de confirmación por consola.
   * No realiza comprobaciones previas sobre el texto recibido.
   *
   * @param tarea Descripción o nombre de la tarea que se desea añadir.
   */
    // METODO 1
    public void agregarTarea(String tarea) {
        tareas.add(tarea);
        System.out.println("Tarea añadida: " + tarea);
    }


    // METODO AUXILIAR - NO DOCUMENTAR
    public void vaciarTareas() {
        tareas.clear();
    }
  /**
   * Muestra por consola todas las tareas almacenadas junto con su índice.
   * Comprueba si la lista está vacía; en ese caso, informa de que no hay
   * tareas pendientes en lugar de recorrer la lista.
   */
    // METODO 2 
    public void mostrarTareas() {
        if (tareas.isEmpty()) {
            System.out.println("No hay tareas pendientes.");
        } else {
            for (int i = 0; i < tareas.size(); i++) {
                System.out.println(i + " - " + tareas.get(i));
            }
        }
    }


    // METODO 3
    public boolean buscarTarea(String tarea) {
        return tareas.contains(tarea);
    }


    // METODO 4 
    public boolean estaVacia() {
        return tareas.isEmpty();
    }


    // METODO 5
    public void eliminarTarea(int posicion) {
        if (posicion >= 0 && posicion < tareas.size()) {
            tareas.remove(posicion);
            System.out.println("Tarea eliminada.");
        } else {
            System.out.println("Posición no válida.");
        }
    }


    // METODO 6
    public int contarTareas() {
        return tareas.size();
    }
}
