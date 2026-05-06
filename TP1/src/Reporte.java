public class Reporte {
    public void generarEncabezado() {
        System.out.println("=== ENCABEZADO DEL REPORTE ===");
    }

    public String obtenerCuerpo() {
        return "Este es el cuerpo del reporte con la data procesada.";
    }

    public void imprimirSecciones(String... secciones) {
        if (secciones.length == 0) {
            System.out.println("No se pasaron secciones para imprimir.");
            return;
        }

        System.out.println("Imprimiendo secciones del reporte:");
        for (String seccion : secciones) {
            System.out.println("- " + seccion);
        }
    }
}
