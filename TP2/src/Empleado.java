//Ejercicio 5.1 (Orden natural con Comparable)

public class Empleado implements Comparable<Empleado>{
    private String nombre;
    private int edad;

    
    @Override
    public int compareTo(Empleado otroEmpleado){
        return this.edad - otroEmpleado.edad;
    }

    @Override
    public String toString() {
        return nombre + "(" + edad + ")";
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public Empleado(String nombre, int edad){
        this.nombre = nombre;
        this.edad = edad;
    }


}
