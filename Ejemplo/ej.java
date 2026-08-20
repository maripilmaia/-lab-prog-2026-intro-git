package ejemplo;

class Contador {
    private int cuenta = 0;

    // Mecanismo de sincronización con synchronized
    public synchronized void incrementar() {
        cuenta++;
    }

    public int getCuenta() {
        return cuenta;
    }
}

public class EjemploSincronizacion {
    public static void main(String[] args) throws InterruptedException {
        Contador contador = new Contador();

        // Hilo 1
        Thread h1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) contador.incrementar();
        });

        // Hilo 2
        Thread h2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) contador.incrementar();
        });

        h1.start();
        h2.start();

        h1.join();
        h2.join();

        System.out.println("Resultado final del contador sincronizado: " + contador.getCuenta());
    }
}