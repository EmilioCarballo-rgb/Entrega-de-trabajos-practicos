public class App{
    public static void main(String[] args) throws Exception {
      /*
        // Ejercicio 1.1 (Extendiendo la clase Thread)
        System.out.println("--- Arancando ejecucion de hilos ---");

        TareaHilo hilo1 = new TareaHilo("A");
        TareaHilo hilo2 = new TareaHilo("B");
        TareaHilo hilo3 = new TareaHilo("C");

        hilo1.start();
        hilo2.start();
        hilo3.start();

        System.out.println("--- El main ya mandó a ejecutar todo ---");


        //Ejercicio 1.2 (Implementando la interfaz Runnable)

        System.out.println("--- Arrancando hilos con Runnable ---");

        TareaRunnable tareaA = new TareaRunnable("A");
        TareaRunnable tareaB = new TareaRunnable("B");

        Thread h1 = new Thread(tareaA);
        Thread h2 = new Thread(tareaB);

        h1.start();
        h2.start();

        System.out.println("Main liberado.");


        //Ejercicio 2.1 (Simulando una anomalía)

        Contador miContador = new Contador();

        Runnable tarea = () -> {
            for (int i = 0 ; i < 1000000; i++) {
                miContador.incrementar();
            }
        };

        Thread hilo4 = new Thread(tarea);
        Thread hilo5 = new Thread(tarea);

        hilo4.start();
        hilo5.start();

        hilo4.join();
        hilo5.join();

        System.out.println("Resultado esperado: 2000000");
        System.out.println("Resultado real: " + miContador.getCuenta());*/


        //Ejercicio 4.1 (Identidad y Prioridades)

        TareaPrioridad tareaP = new TareaPrioridad();

        Thread hiloBaja = new Thread(tareaP, "HILO-BAJO");
        Thread hiloAlta = new Thread(tareaP, "HILO-ALTO");

        hiloBaja.setPriority(Thread.MIN_PRIORITY); 
        hiloAlta.setPriority(Thread.MAX_PRIORITY);

        System.out.println("Arrancando hilos con prioridades 1 y 10...");
        hiloBaja.start();
        hiloAlta.start();

        //Ejercicio 4.2 (Espera e Interrupción)

        Thread hiloPesado = new Thread(new TareaLarga());
        System.out.println("Main: Esperando hilo pesado");

        hiloPesado.join();

        System.out.println("Main: El hilo pesado ya finalizo");
    }
}
