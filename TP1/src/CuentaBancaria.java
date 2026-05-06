public class CuentaBancaria {
    private double saldo;
    private int numeroCuenta;

    public CuentaBancaria() {

    }

    public CuentaBancaria(double saldo, int numeroCuenta) {
        this.saldo = saldo;
        this.numeroCuenta = numeroCuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public int getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(int numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public void depositar(double monto) {
        if (monto > 0) {
            this.saldo += monto;
            System.out.println("Depósito exitoso. Nuevo saldo: $" + this.saldo);
        } else {
            System.out.println("Error: No podés depositar un monto negativo o cero.");
        }
    }

    public void MostrarInfo() {
        System.out.println("Cuenta N°: " + this.numeroCuenta + " | Saldo: $" + this.saldo);
    }
}
