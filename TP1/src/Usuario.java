public class Usuario {
    private String nombre;
    private int edad;
    private String correo;
    private int telefono;

    public Usuario() {
    }

    public Usuario(String nombre) {
        this.nombre = nombre;
    }

    public Usuario(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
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

    public void actualizarPerfil(String correo) {
        this.correo = correo;
        System.out.println("Perfil actualizado. Nuevo correo: " + this.correo);
    }

    public void actualizarPerfil(String correo, int telefono) {
        this.correo = correo;
        this.telefono = telefono;
        System.out.println("Perfil actualizado completo. Correo: " + this.correo + " | Teléfono: " + this.telefono);
    }
}
