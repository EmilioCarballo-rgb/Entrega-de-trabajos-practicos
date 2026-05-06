import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class App extends Metodos{
    public static void main(String[] args) throws Exception {
       //Ejercicio 1.1 (Bloques try/catch y captura de información

       String texto = "abc";

       try {
            int numero = Integer.parseInt(texto);
            System.out.println("El numero es: " + numero);
       } catch (NumberFormatException e){
            System.out.println("No se pudo encontrar el numero");
            System.out.println("Mensaje del error: " + e.getMessage());
            System.out.println("Tipo de excepcion: " + e.getClass().getName());
       }

       System.out.println("\nEl progama continua.");

       simularDivision();

       //Ejercicio 1.3 (Uso de multi-catch): 

       String entrada = "0";

       try {
        int numero = Integer.parseInt(entrada);

        int resultado = 100 / numero;

        System.out.println("El resultado de 100 / " + numero + " es: " + resultado);
       } catch (NumberFormatException | ArithmeticException e){
        System.out.println("Error de calculo o conversion: " + e.getMessage());
        System.out.println("La que fallo fue: " + e.getClass().getName());
       }

       //Ejercicio 2.1 (Validar entradas y Fallar Rápido / Fail-fast)

       try {
        registrarUsuario("", -5);
       }catch (IllegalArgumentException e){
        System.out.println("Error: " + e.getMessage());
       }

       //Ejercicio 2.2 (Uso de mensajes claros y captura específica)

       try {
        registrarUsuario("", 24);
       }catch (IllegalArgumentException e){
        System.out.println("Error en los datos: " + e.getMessage());
       }

       //Ejercicio 3.1 (Excepción Checked Personalizada): 

       CuentaBancaria miCuenta = new CuentaBancaria (5000);
       try{
          miCuenta.retirar(7000);
       } catch(SaldoInsuficienteException e){
          System.out.println("Aviso del banco: " + e.getMessage());
       }

       //Ejercicio 3.2 (Excepción Unchecked Personalizada)

       try {
          crearProducto("Hamburguesa Chesse", -50);
       } catch (ProductoInvalidoException e) {
          System.out.println("Error de producto: " + e.getMessage());
       }


    //Ejercicio 4.1 (Manejo de archivos con try-with-resources)

    System.out.println("\n ---- Leyendo archivo con Try-with-Resources ----");

       try(BufferedReader br = new BufferedReader(new FileReader("persona.txt"))){
          String linea;
          while ((linea = br.readLine()) != null) {
               System.out.println("Leido: " + linea);
          }
       } catch (IOException e) {
          System.out.println("Error al procesar el archivo" + e.getMessage());
       }
    }

}



     
