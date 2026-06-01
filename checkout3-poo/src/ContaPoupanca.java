class ContaPoupanca extends Conta implements IRentavel{
    public ContaPoupanca(Cliente cliente, long numeroConta) {
        super(cliente, numeroConta);
    }

    // A conta poupança rende juros positivos sobre o saldo, diferente da conta corrente
    @Override
    public void render() {
        if (this.saldo > 0F) {
            this.saldo = this.saldo + (this.saldo * this.getTaxaJurosMensal());
        }
    }

    @Override
    public float getTaxaJurosMensal() {
        return 0.005F;
    }
}
