import java.util.HashMap;
import java.util.List;

public class Banco {

    // Agregação: Um banco é composto por multiplas contas bancarias
    HashMap<Long, Conta> contas = new HashMap<>();

    public void addConta(Conta conta){
        this.contas.put(conta.numeroConta, conta);
    }

    // Encapsulamento de metodo: a lógica de transação está encapsulada no metodo transferir
    public void transferir(Transacao transacao){
        try {

            Conta contaQueVaiPagar = transacao.getContaLiquidada();

            Conta contaQueVaiReceber = transacao.getContaCompensada();

            contaQueVaiPagar.debitar(transacao.getValor());
            contaQueVaiReceber.creditar(transacao.getValor());

            contaQueVaiPagar.addTransacao(transacao);
            contaQueVaiReceber.addTransacao(transacao);

        } catch (SaldoInsuficienteException e){
            System.out.println("Uma das contas não tem saldo suficiente");

        }
    }

}
