
//Ejercicio 4.2 (Espera e Interrupción)

public class TareaLarga implements Runnable {
    @Override
    public void run() {
        System.out.println("Hilo secundario: Arrancando tarea pesada ");

        try {
            Thread.sleep(5000);
            System.out.println("Hilo secundario: Tarea terminada");
        } catch (InterruptedException e) {
            System.out.println("Hilo secundario: Interrumpido");
        }
    }
}
