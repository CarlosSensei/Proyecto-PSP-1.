
import java.util.LinkedList;
import java.util.Queue;

/**
 * Este es el recurso compartido.
 * Además es la clase monitor ya que controla que la cafetera no deposite más cafes
 * si el depósito está lleno y que los profesores no cojan cafes si el depósito está vacio.
 * los cafes disponibles se van creando en una cola hasta llegar a la capacidad máxima.
 */

public class DepositoCafe {

    private Queue<String> cafes;
    private int capacidadMaxima;

    // Metodo constructor.
    public DepositoCafe(int capacidadMaxima){
        this.capacidadMaxima = capacidadMaxima;
        this.cafes = new LinkedList<>();
    }

    // Metodo para depositar los cafes en el depósito.
    public synchronized void depositar(String cafe) throws InterruptedException {
        while (cafes.size() == capacidadMaxima) {
            System.out.println("Depósito lleno. La cafetera está en pausa...");
            // Bloqueo de los hilos por deposito lleno hasta que tenga espacio disponible.
            wait();
        }

        cafes.add(cafe);
        System.out.println("Cafetera preparando y depositando " + cafe +
                ". En depósito hay: " + cafes.size() + " cafés");

        // despierta todos los hilos ya que hay disponibilidad.
        notifyAll();
    }

    //Metodo sincronizado donde los profesores retiran los cafés.
    public synchronized String retirar(String nombreProfesor) throws InterruptedException {
        while (cafes.isEmpty()) {
            System.out.println("Depósito vacío. Profesor " + nombreProfesor + " en espera...");
            // bloqueo de los hilos por falta de cafes disponibles.
            wait();
        }

        String cafe = cafes.remove();
        System.out.println("Profesor " + nombreProfesor + " retira " + cafe +
                ". En depósito hay: " + cafes.size() + " cafés");

        // despierta todos los hilos por disponibilidad.
        notifyAll();
        return cafe;
    }

}
