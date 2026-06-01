public class Main {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Lorena","Trindade");
        ContaCorrente contaCorrente = new ContaCorrente(cliente, 1234L);

        contaCorrente.exibirSaldo();

        contaCorrente.depositar(100F);

        contaCorrente.saque(125F);

        contaCorrente.render();

        contaCorrente.exibirSaldo();
    }
}

