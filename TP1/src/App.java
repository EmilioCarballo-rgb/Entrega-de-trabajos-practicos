public class App {
    public static void main(String[] args) throws Exception {

        CuentaBancaria cliente = new CuentaBancaria();
        cliente.setNumeroCuenta(21);
        cliente.setSaldo(0);
        cliente.depositar(209);
        cliente.depositar(-50);
        cliente.MostrarInfo();

        SistemaGestor gestor = new SistemaGestor();
        gestor.MostrarInfo();
        Reporte rep = new Reporte();
        rep.generarEncabezado();
        System.out.println(rep.obtenerCuerpo());

        rep.imprimirSecciones("Ventas", "Marketing", "Soporte");
        rep.imprimirSecciones();

        Usuario usu1 = new Usuario("Emi", 24);
        usu1.actualizarPerfil("emi@mail.com");
        usu1.actualizarPerfil("emi@mail.com", 123456789);
    }
}
