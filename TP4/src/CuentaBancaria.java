//Ejercicio 3.1 (Excepción Checked Personalizada):

public class CuentaBancaria {
    private double saldo;
     
     public CuentaBancaria(double saldoInicial) {
          this.saldo = saldoInicial;
     }

     public void retirar(double monto) throws SaldoInsuficienteException {
          if (monto > saldo) {
               throw new SaldoInsuficienteException("Saldo insuficiente. Tenes $" + saldo + " pero queres sacar $ " + monto);
          }
          saldo -= monto;
          System.out.println("Retiro exitoso. Nuevo saldo: $" + saldo);

     }
}
