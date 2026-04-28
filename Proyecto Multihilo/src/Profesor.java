import java.util.Random;

/**
 * La clase profesor representa a las personas que usan la cafetera a través del depósito
 * compartido. Tardan un tiempo aleatorio en beber y querer otro café.
 * Recogen el numero máx de cafes determinado en el main.
 */

public class Profesor implements Runnable{

    private String nombre;
    private DepositoCafe deposito;
    private int cafesAConsumir;
    private Random random;

    // Metodo constructor.
    public Profesor(String nombre, DepositoCafe deposito, int cafesAConsumir) {
        this.nombre = nombre;
        this.deposito = deposito;
        this.cafesAConsumir = cafesAConsumir;
        this.random = new Random();
    }

    @Override
    public void run() {
        try {
            for(int i = 1; i <= cafesAConsumir; i++){

                // Intenta retirar un café del deposito.
                String cafe = deposito.retirar(nombre);

                //Previsión parcialmente aleatoria del tiempo que tarda en beber el cafe.
                Thread.sleep(500 + random.nextInt(700));

                System.out.println("Profesor " + nombre + " termina de beber " + cafe);
            }

            System.out.println("Profesor " + nombre + " ya no quiere más café.");

        } catch (InterruptedException e) {
            //interrumpimos hilo en caso de error.
            Thread.currentThread().interrupt();
            System.out.println("Error: Profesor " + nombre + " interrumpido");
        }
    }

}
