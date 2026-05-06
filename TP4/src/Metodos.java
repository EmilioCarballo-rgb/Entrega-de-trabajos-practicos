public class Metodos {
    
    //Ejercicio 1.2 (El bloque finally)

    public static void simularDivision() {

        try {
            System.out.println("Intentando dividir por 0...");
            int resultado = 10 / 0;
        
            System.out.println("El resultado es: " + resultado);
        } catch(ArithmeticException e){
            System.out.println("Error: " + e.getMessage() + "\nNo podes dividir por 0.");
        } finally {
            System.out.println("Limpieza final.");
        }
    

    }
    //Ejercicio 2.1 (Validar entradas y Fallar Rápido / Fail-fast)

    public static void registrarUsuario(String nombre, int edad){
        if (nombre == null || nombre.isBlank()){
            throw new IllegalArgumentException("El nombre no puede estar vacio.");
        } if (edad < 0) {
            throw new IllegalArgumentException("La edad no puede ser menor a 0");
        }
        System.out.println("Usuario registrado: " + nombre + "(" + edad + " años)");
    }

     //Ejercicio 3.1 (Excepción Checked Personalizada):
     
     public static void realizarRetiro(CuentaBancaria cuenta, double monto) throws SaldoInsuficienteException {
        cuenta.retirar(monto);
     }

     //Ejercicio 3.2 (Excepción Unchecked Personalizada)

     public static void crearProducto(String nombre,double precio){
        new Producto(nombre, precio);
     }
}
