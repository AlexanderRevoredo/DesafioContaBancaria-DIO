public class ContaCorrente extends Conta {
    private static final double TAXA = 0.50; // exemplo de taxa por saque

    public ContaCorrente(int numero, String titular) {
        super(numero, titular);
    }

    @Override
    public void sacar(double valor) {
        double valorComTaxa = valor + TAXA;
        if (valorComTaxa <= saldo) {
            super.sacar(valorComTaxa);
        } else {
            System.out.println("Saldo insuficiente para saque na Conta Corrente!");
        }
    }
}
