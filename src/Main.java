public class Main {
    public static void main(String[] args) {

        System.out.println("=== CUENTA DE AHORROS ===");
        CuentaAhorros ca = new CuentaAhorros("1234", "Edwin", 200);

        ca.depositar(300);
        ca.retirar(450);
        System.out.println();
        System.out.println("\n=== CUENTA CORRIENTE ===");
        CuentaCorriente cc = new CuentaCorriente("5678", "Edwin", 1000);

        cc.retirar(1200);
        cc.transferir(300, "9876");
        System.out.println();
        System.out.println("=== SALDOS FINALES ===");
        System.out.println("Cuenta Ahorros: $" + ca.consultarSaldo());
        System.out.println("Cuenta Corriente: $" + cc.consultarSaldo());
    }
}
