package domain.transacao;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transacao {

    private final LocalDateTime dataMovimentacao;
    private final BigDecimal valor;
    private final BigDecimal saldo;
    private final TipoTransacao tipoTransacao;
    private LocalDateTime dataHora;


    public Transacao(BigDecimal valor, TipoTransacao tipoTransacao, BigDecimal saldo) {

        this.dataMovimentacao = LocalDateTime.now();
        this.valor = valor;
        this.saldo = saldo;
        this.tipoTransacao = tipoTransacao;
        this.dataHora = LocalDateTime.now();

    }

    public LocalDateTime getDataMovimentacao() {
        return dataMovimentacao;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public TipoTransacao getTipoTransacao() {
        return tipoTransacao;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        String dataFormatada = dataHora.format(formatador);

        return String.format("Valor: %s%nTipo de transacao: %s%nData da trasancao: %s%nSaldo restante: %s",
                getValor(), getTipoTransacao(), dataFormatada, getSaldo());
    }
}
