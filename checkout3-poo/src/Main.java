import java.util.Date;

public class Main {
    public static void main(String[] args) {

        Banco banco = new Banco();

        CPF cpfA = new CPF("894.919.010-95");
        CPF cpfB = new CPF("368.548.400-15");

        Cliente clienteA = new Cliente("Lorena", "Trindade", cpfA);
        Cliente clienteB = new Cliente("Maggie", "Trindade",  cpfB);

        ContaPoupanca contaPoupanca = new ContaPoupanca(clienteA, 1111L);
        ContaCorrente contaCorrente = new ContaCorrente(clienteB, 2222L, -100F);

        contaCorrente.depositar(100);
        contaPoupanca.depositar(100);

        banco.addConta(contaCorrente);
        banco.addConta(contaPoupanca);

        contaCorrente.exibirSaldo();
        contaPoupanca.exibirSaldo();

        contaCorrente.depositar(1000);
        contaCorrente.exibirSaldo();

        Transacao transacao = new Transacao(contaCorrente, contaPoupanca, 100F, new Date() );
        banco.transferir(transacao);

        contaCorrente.exibirSaldo();
        contaPoupanca.exibirSaldo();





    }
}

