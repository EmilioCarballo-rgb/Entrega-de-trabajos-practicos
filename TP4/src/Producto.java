//Ejercicio 3.2 (Excepción Unchecked Personalizada)

public class Producto {
    public Producto(String nombre, double precio) {
        if (precio <= 0) {
            throw new ProductoInvalidoException("Precio invalido: " + precio);
        }
        System.out.println("Producto creado: " + nombre);
    }
}
