import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Extrato { // DTO data transfer object

    Date periodoInicio;
    Date periodoFim;
    List<Transacao> transacaoList;

    public Extrato(Date inicio, Date fim, List<Transacao> transacaoList) {
        this.periodoFim = fim;
        this.periodoInicio = inicio;

        this.transacaoList = new ArrayList<>();
        for ( Transacao t : transacaoList ){
            if( t.getData().after(inicio) && t.getData().before(fim)){
                this.transacaoList.add(t);
            }
        }

        this.transacaoList = transacaoList;
    }
