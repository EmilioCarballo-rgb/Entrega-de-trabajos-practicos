// Ejercicio 1.1 (Extendiendo la clase Thread)

public class TareaHilo extends Thread {
    private String nombre;

    public TareaHilo(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void run(){
        for (int i = 1; i <= 5; i++) {
            System.out.println("Hilo [" + nombre + "] imprimiendo: " + i);

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println("Se interrumpio el hilo");
            }
        }
    }
}
