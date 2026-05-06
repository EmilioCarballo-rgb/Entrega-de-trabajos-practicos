import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntPredicate;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class App {
    public static void main(String[] args) throws Exception {
        //Ejercicio 1.1 (Interfaces Base)

        //Esto es Lambda
        Predicate<Integer> esPar = (n) -> n % 2 == 0;

        System.out.println(esPar.test(10));
        System.out.println(esPar.test(7));

        Function<String , Integer> contarLetras = (texto) -> texto.length();

        int largo = contarLetras.apply("Independiente");
        System.out.println(largo);

        Consumer<Integer> imprimirNumero = (n) -> System.out.println("El número es: " + n);
        imprimirNumero.accept(24);

        Supplier<Double> generarAleatorio = () -> Math.random();
        System.out.println("Numero aleatorio generado: " + generarAleatorio.get());

        //Ejercicio 1.2 (Ordenación con Comparator)

        List<String> palabras = new ArrayList<>();

        palabras.add("Programación");
        palabras.add("Emilio");
        palabras.add("JAVA");
        palabras.add("Independiente");
        palabras.add("Sol");

        System.out.println("Original: " + palabras);

        palabras.sort((a, b) -> a.length() - b.length());

        System.out.println("Ordenadas por largo: " + palabras);

        //Ejercicio 1.3 (Variantes Primitivas)

        IntPredicate esParPrimitivo = (n) -> n % 2 == 0;

        System.out.println(esParPrimitivo.test(24));

        ToIntFunction<String> contarLetrasPrimitivo = (texto) -> texto.length();

        int largo1 = contarLetrasPrimitivo.applyAsInt("Bruta Burgers");
        System.out.println("Largo: " + largo1);

        //Ejercicio 2.1 (Creación y Extracción)

        long numeros = Stream.of(2,3,1,3,5,6,7,7)
            .distinct()
            .skip(1)
            .limit(3)
            .count();

            System.out.println("Lista de numeros: " + numeros);

        //Ejercicio 2.2 (Filtrado y Procesamiento Intermedio)

        long numeros1 = Stream.of(2,3,1,3,5,6,7,7)
            .filter(n -> n > 3)
            .peek(n -> System.out.println("Paso por el filtro: " + n))
            .count();

        System.out.println("Total de numeros que cumplieron la condición" + numeros1);

        //Ejercicio 3.1 (Transformación con Map)

        Stream.of("Juan", "Franquicia", "Mocho")
            .map(s -> s.toUpperCase())
            .forEach(nombre -> System.out.println(nombre));

        //Ejercicio 3.2 (Map a tipos primitivos)

        int sumaTotal = Stream.of("Roberto", "Carlos", "Ramon")
            .mapToInt(s -> s.length())
            .sum();

        System.out.println("La suma total de las letras es:" + sumaTotal);
        
        // Ejercicio 3.3 (Aplanamiento con flatMap)

        List<List<String>> datos = new ArrayList<>();
        datos.add(Arrays.asList("Emi","Juan","Ignacio"));
        datos.add(Arrays.asList("German", "Lucas"));
        datos.add(Arrays.asList("Facundo", "Nidia", "Miguel"));

        long total = datos.stream()
            .flatMap(l -> l.stream())
            .filter(nombre -> nombre.length() > 4)
            .count();

        System.out.println("Nombres con mas de 4 letras: " + total);

        //Ejercicio 3.4 (Ordenación)

        System.out.println("Orden Alfabetico: ");
        Stream.of("Zaira", "Wanda", "China", "Angel")
            .sorted()
            .forEach(s -> System.out.println(s));
        
            System.out.println("Ordenar por largo: ");
        Stream.of("Programacion", "Emi", "Java", "Independiente")
            .sorted((a,b) -> a.length() - b.length())
            .forEach(s -> System.out.println(s));


        //Ejercicio 4.1 (Comprobaciones lógicas)

        boolean algunoMayorA5 = Stream.of(2,5,7,8,3,9)
            .anyMatch(n -> n > 5);

        boolean todosMayoresA5 = Stream.of(2,5,6,1,5,7,6)
            .allMatch(n -> n > 5);

        boolean ningunoNegativo = Stream.of(1,2,3,4,5,9)
            .noneMatch(n -> n < 0);

        System.out.println("¿Hay alguno mayor a 5?: " + algunoMayorA5);   
        System.out.println("¿Son todos mayores a 5?: " + todosMayoresA5);  
        System.out.println("¿Ninguno es menor a 0?: " + ningunoNegativo);  

        //Ejercicio 4.2 (Búsqueda y Clase Optional)

        Optional<Integer> primerPar = Stream.of(1,3,9,5,7)
            .filter(n -> n % 2 == 0)
            .findFirst();

        if (primerPar.isPresent()) {
            Integer resultado = primerPar.get();
            System.out.println("El primer numero par encontrado es: " + resultado);
        } else {
            System.out.println("No se encontro ningun numero par.");
        }

        //Ejercicio 4.3 (Reducción)

        Stream<Integer> num = Stream.of(12,34,65,7);
        Optional<Integer> sumTotal = num.reduce((a,b) -> a + b);

        if (sumTotal.isPresent()){
            System.out.println("La suma total es: " + sumTotal.get());
        }

        //Ejercicio 4.4 (Reducción a Colección)

        List<Integer> numerosConDuplicados = Arrays.asList(1,2,3,4,5,4,5);

        System.out.println("Lista con duplicados: " + numerosConDuplicados);

        List<Integer> listaLimpia = numerosConDuplicados.stream()
            .distinct()
            .collect(Collectors.toList());
        
        System.out.println("Lista sin repetidos: " + listaLimpia);

    }
}
