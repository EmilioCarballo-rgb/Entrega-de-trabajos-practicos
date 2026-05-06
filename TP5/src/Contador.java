

public class Contador {
    private int cuenta = 0;

    //Ejercicio 2.1 (Simulando una anomalía)

    /*public void incrementar(){
        cuenta++;
    }
    public int getCuenta(){
        return cuenta;
    }*/

    //Ejercicio 3.1 (Sincronización de métodos)

    /*public synchronized void incrementar(){
        cuenta++;
    }
    public int getCuenta(){
        return cuenta;
    }*/

    //Ejercicio 3.2 (Bloques sincronizados)

    public void incrementar() {
        synchronized(this) {
            this.cuenta++;
        }
    }

    public int getCuenta(){
        return cuenta;
    }   
}
