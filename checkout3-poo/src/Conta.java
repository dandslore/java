import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/*
* Abstração:
* Classe abstrata conta. Essa classe não pode ser instanciada,
* apenas pode ser estendida/herdada
*  */
public abstract class Conta {
    Cliente cliente;
    long numeroConta;
    float saldo;
    List<Transacao> transacaoList = new ArrayList<>();

    public Conta(Cliente cliente, long numeroConta) {
        this.cliente = cliente;
        this.numeroConta = numeroConta;
    }

    // Criar a abstração extrato
    public Extrato getExtrato(Date inicio, Date fim){
        Extrato extrato = new Extrato(
                inicio,
                fim,
                this.transacaoList
        );
        return extrato;
    }

    public void exibirSaldo() {
        System.out.println("Saldo atual: " + this.saldo);
    }

    public long getNumeroConta() {
        return this.numeroConta;
    }

    public void depositar(float deposito) {
        this.saldo += deposito;
    }

    public void saque(float valorSaque) {
        if (valorSaque >= this.saldo ) {
            System.out.println("Saldo insuficiente!");
            return;
        }
        this.saldo -= valorSaque;
    }

    public void debitar(float valor) throws SaldoInsuficienteException {

        if(valor > this.saldo){
            throw new SaldoInsuficienteException("Saldo insuficiente");
        }

        this.saldo -= valor;
    }

    public void creditar(float valor) {
        this.saldo += valor;
    }

    public void addTransacao(Transacao transacao) {
        this.transacaoList.add(transacao);
    }
}
