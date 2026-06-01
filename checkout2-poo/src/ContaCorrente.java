class ContaCorrente {
    float juros = 0.01F;
    float saldo;
    float limiteChequeEspecial = -200F;
    Cliente cliente;
    long numeroConta;

    public ContaCorrente(Cliente cliente, long numeroConta) {
        this.cliente = cliente;
        this.numeroConta = numeroConta;
    }

    public void depositar(float deposito) {
        this.saldo += deposito;
    }

    public void saque(float valorSaque) {
        // Verificar se pode sacar
        float previsaoDoValorQueVaiFicarNaContaDepoisDoSaque = this.saldo - valorSaque;

        if (previsaoDoValorQueVaiFicarNaContaDepoisDoSaque < this.limiteChequeEspecial) {
            System.out.println("Limite insuficiente!");
        } else {
            this.saldo = previsaoDoValorQueVaiFicarNaContaDepoisDoSaque;
        }
    }

    public void render() {
        if (this.saldo > 0F) {
            this.saldo = this.saldo + (this.saldo * this.juros);
        }

    }

    public void exibirSaldo() {
        System.out.println("Saldo atual: " + this.saldo);
    }

    public long getNumeroConta() {
        return this.numeroConta;
    }

}
