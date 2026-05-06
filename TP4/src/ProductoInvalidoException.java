//Ejercicio 3.2 (Excepción Unchecked Personalizada)

public class ProductoInvalidoException extends RuntimeException {
    public ProductoInvalidoException(String mensaje) {
        super(mensaje);
    }
}
