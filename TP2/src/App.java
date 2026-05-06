import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class App {
    public static void main(String[] args) throws Exception {
        // Ejercicio 1.1 (Creación, actualización y recuperación):
       int [] enteros = new int[5];

       enteros [0] = 1;
       enteros [1] = 2;
       enteros [2] = 3;
       enteros [3] = 4;
       enteros [4] = 5;
       
        System.out.println(enteros[2]);
        enteros [2] = 10;
        System.out.println(enteros[2]);

        System.out.println(enteros[enteros.length-1]);

        //Ejercicio 1.2 (Ordenamiento y Búsqueda)

        String [] nombres = {"Emilio", "Franco", "Bruno", "Tomas", "Zulma"};

        Arrays.sort(nombres);

        System.out.println("Los nombres son: " + Arrays.toString(nombres));

        System.out.println("La posicion del nombre buscado es: "+ Arrays.binarySearch(nombres, "Emilio"));

        //Ejercicio 2.1 (Operaciones CRUD en ArrayList)

        List<String> lista = new ArrayList<>();
        lista.add("Emilio");
        lista.add("Franco");
        lista.add("Brunito");

        lista.set(2,"Pajitas");

        System.out.println("El nombre de la posicion 0 es: " + lista.get(0));

        lista.remove(2);

        //Ejercicio 2.2 (Listas Inmutables vs LinkedList)

        List <String> inmutable = List.of("Java","C++","Phyton");

        try{
            inmutable.add("JavaScript");
        } catch (UnsupportedOperationException e) {
            System.out.println("Error: No se puede modificar una lista inmutable.");
        }

        List<String> mutable = new LinkedList<>(inmutable);

        mutable.add("JavaScript");
        System.out.println("Lista: " + mutable);

        //Ejercicio 3.1 (Unicidad en Sets)

        Set<Integer> miConjunto = new HashSet<>();

        miConjunto.add(10);
        miConjunto.add(5);
        miConjunto.add(10);
        miConjunto.add(15);

        System.out.println("Tamaño: "+ miConjunto.size());

        System.out.println("Contiene el numero: " + miConjunto.contains(5));

        miConjunto.remove(5);

        System.out.println("Conjunto: " + miConjunto);

        //Ejercicio 3.2 (Colas de doble extremo con ArrayDeque)

        Deque<Integer> coleccion = new ArrayDeque<>();

        coleccion.addFirst(2);
        coleccion.addFirst(1);
        coleccion.addLast(3);

        System.out.println("Coleccion: " + coleccion);

        coleccion.removeFirst();
        coleccion.removeLast();

        System.out.println("Nueva coleccion: " + coleccion);


        //Ejercicio 4.1 (Manejo de HashMap)

        HashMap<Integer, String> usuarios = new HashMap<>();
        
        usuarios.put(43490580, "Emilio");
        usuarios.put(43680540 , "Francisco");
        usuarios.put(42576482, "Rodrigo");

        String nombre1 = usuarios.get(43490580);

        System.out.println("El usuario buscado es: " + nombre1);

        //Ejercicio 4.2 (Ordenamiento con TreeMap)

        Map<Integer, String> user = new TreeMap<>();

        user.put(3, "Tomas");
        user.put(1, "Alvaro");
        user.put(2, "Roncaglia");

        Set<Integer> lasClaves = user.keySet();

        for (Integer clave : lasClaves) {
            String valor = user.get(clave);
            System.out.println("Clave: " + clave + " | Valor: " + valor);
        }


        //Ejercicio 5.1 (Orden natural con Comparable)

        List <Empleado> lista2 = new ArrayList<>();

        lista2.add(new Empleado("Emilio" , 24));
        lista2.add(new Empleado("Micaela", 22));
        lista2.add(new Empleado("Pancracip", 20));

        System.out.println("Antes de ordenar: " + lista2);

        Collections.sort(lista2);

        System.out.println("Ordenados por edad: " + lista2);



        //Ejercicio 5.2 (Orden personalizado con Comparator)
        
        List <Empleado> lista3 = new ArrayList<>();

        lista3.add(new Empleado("Bruno", 19));
        lista3.add(new Empleado("Mariela", 34));
        lista3.add(new Empleado("Carlos", 28));

        ComparadorNombre xNombre = new ComparadorNombre();

        Collections.sort(lista3, xNombre);

        System.out.println("Ordenado por nombre: " + lista3);
    }

}
