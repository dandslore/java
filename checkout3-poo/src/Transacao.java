import java.util.Date;

public class Transacao {

    public Transacao(Conta contaLiquidada, Conta contaCompensada, float valor, Date data) {
        this.contaLiquidada = contaLiquidada;
        this.contaCompensada = contaCompensada;
        this.valor = valor;
        this.data = data;
    }

    Conta contaLiquidada;
    Conta contaCompensada;
    float valor;

    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }

    Date data;

    public float getValor() {
        return valor;
    }

    public void setValor(float valor) {
        this.valor = valor;
    }

    public Conta getContaLiquidada() {
        return contaLiquidada;
    }

    public void setContaLiquidada(Conta contaLiquidada) {
        this.contaLiquidada = contaLiquidada;
    }

    public Conta getContaCompensada() {
        return contaCompensada;
    }

    public void setContaCompensada(Conta contaCompensada) {
        this.contaCompensada = contaCompensada;
    }
}
