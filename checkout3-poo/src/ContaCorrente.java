class ContaCorrente extends Conta implements IRentavel{
    float limiteChequeEspecial = -200F;

    public ContaCorrente(Cliente cliente, long numeroConta, float limiteChequeEspecial) {
        super(cliente, numeroConta);
        this.limiteChequeEspecial = limiteChequeEspecial;
    }

    @Override
    public void saque(float valorSaque) {
        // Verificar se pode sacar
        float previsaoDoValorQueVaiFicarNaContaDepoisDoSaque = this.saldo - valorSaque;

        if (previsaoDoValorQueVaiFicarNaContaDepoisDoSaque < this.limiteChequeEspecial) {
            System.out.println("Limite insuficiente!");
            return;
        }
        this.saldo -= previsaoDoValorQueVaiFicarNaContaDepoisDoSaque;

    }

    // A conta corrente não rende juros positivos, ela rende juros sobre a dívida no cheque especial
    @Override
    public void render() {
        if (this.saldo < 0F) {
            this.saldo = this.saldo + (this.saldo * this.getTaxaJurosMensal());
        }
    }

    @Override
    public float getTaxaJurosMensal() {
        return 0.08F;
    }
}
