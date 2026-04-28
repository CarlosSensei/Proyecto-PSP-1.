import java.util.Random;

/**
 * La cafetera prepara los cafés y los intenta depositar en el depósito compartido.
 * Tarda un tiempo aleatorio en preparar los cafes.
 * la cafetera tiene un número máx de cafes a realizar determinado en el main.
 */

public class Cafetera implements Runnable {
    private DepositoCafe deposito;
    private int totalCafes;
    private Random random;

    // Metodo constructor.
    public Cafetera(DepositoCafe deposito, int totalCafes) {
        this.deposito = deposito;
        this.totalCafes = totalCafes;
        this.random = new Random();
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= totalCafes; i++) {
                // tiempo de preparación parcialmente aleatorio
                Thread.sleep(300 + random.nextInt(500));
                String cafe = "Cafe-" + i;

                //deposita el cafe en el deposito compartido.
                deposito.depositar(cafe);
            }

            System.out.println("Cafetera completa. Todos los cafés han sido preparados.");

        } catch (InterruptedException e) {
            // interrumpimos hilo en caso de error.
            Thread.currentThread().interrupt();
            System.out.println("Error: Cafetera interrumpida.");
        }
    }


}
