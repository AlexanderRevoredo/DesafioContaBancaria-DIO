public class Main {
    public static void main(String[] args) {
        Conta cc = new ContaCorrente(1001, "Alice");
        Conta cp = new ContaPoupanca(2001, "Alexander");

        cc.depositar(1000);
        cp.depositar(500);

        cc.sacar(200);
        cc.transferir(300, cp);

        System.out.println("Saldo da Conta Corrente de Alice: R$" + cc.getSaldo());
        System.out.println("Saldo da Conta Poupança de Bob: R$" + cp.getSaldo());
    }
}
