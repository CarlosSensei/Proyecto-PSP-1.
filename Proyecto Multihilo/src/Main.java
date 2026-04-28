/**
 * Clase Main. Crea el deposito con la capacidad máxima,
 * la cafetera con la producción máxima y los profesores con el número de cafes
 * que consumiran entre todos.
 */

public class Main {
    public static void main(String[] args) {

        // Definimos el recurso compartido con la capacidad máxima.
        DepositoCafe deposito = new DepositoCafe(5);

        // La cafetera con la producción máxima.
        Cafetera cafetera = new Cafetera(deposito, 20);

        // Los profesores con el consumo de cafés cada uno (20 en total).
        Profesor Ana = new Profesor("Ana", deposito, 7);
        Profesor Javier = new Profesor("Javier", deposito, 6);
        Profesor Carlos = new Profesor("Carlos", deposito, 7);

        //Creamos los hilos.
        Thread h1 = new Thread(cafetera, "Cafetera");
        Thread h2 = new Thread(Ana, "Ana");
        Thread h3 = new Thread(Javier, "Javier");
        Thread h4 = new Thread(Carlos, "Carlos");

        //Arrancamos los hilos
        h1.start();
        h2.start();
        h3.start();
        h4.start();

        // Esperamos a que todos los hilos terminen
        try {
            h1.join();
            h2.join();
            h3.join();
            h4.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Error: ejecución del programa interrumpido.");
        }

        System.out.println("Todos los cafés servidos correctamente.");
        System.out.println("Ejercicio realizado.");


    }
}