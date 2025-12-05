public class CuentaCorriente implements OperacionesBancarias, Transferible{
    private String numeroCuenta;
    private String titular;
    private double saldo;
    private static final double sobregiro = -500;

    public CuentaCorriente(String numeroCuenta, String titular, double saldo){
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldo = saldo;
    }

    @Override
    public void depositar(double monto) {
        saldo += monto;
        System.out.println("Deposito: $"+monto+" - Saldo: $"+ saldo);
    }

    @Override
    public boolean retirar(double monto) {
        if (saldo - monto >= sobregiro){
            saldo -= monto;
            System.out.println("Retiro: $"+monto+" - Saldo: "+ saldo);
            if (saldo < 0){
                System.out.print("(Sobregiro Usado)");
            }
            return true;
        }
        System.out.println("No se puede retirar, supera el sobregiro permitido.");
        return false;
    }

        @Override
    public double consultarSaldo() {
        return saldo;
    }

    @Override
    public boolean transferir(double monto, String cuentaDestino) {
        if (saldo - monto >= sobregiro){
            saldo -= monto;
            System.out.println("\nTranseferencia: $"+monto+" a cuenta"+cuentaDestino+" - Saldo: $"+saldo);
            return true;
        }
        System.out.println("Transferencia fallida, supera el sobregiro. ");
        return false;
    }
}
