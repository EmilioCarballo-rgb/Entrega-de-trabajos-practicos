
//Ejercicio 4.1 (Identidad y Prioridades)
public class TareaPrioridad implements Runnable {

    @Override
    public void run(){
        for (int i = 1; i <= 5; i++) {
            System.out.println("Ejecutando: " + Thread.currentThread().toString() + " - Iteración: " + i);
        try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
