//Ejercicio 3.1 (Excepción Checked Personalizada):

public class SaldoInsuficienteException extends Exception {
    public SaldoInsuficienteException(String mensaje) {
        super(mensaje);
    }
}
