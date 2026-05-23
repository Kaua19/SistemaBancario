package domain.conta;

import exception.DadoInvalidoException;
import exception.OperacaoInvalidaException;
import domain.enums.Status;
import domain.pessoa.Cliente;
import domain.transacao.TipoTransacao;
import domain.transacao.Transacao;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;

public abstract class Conta {

    private static AtomicLong idConta;
    private final long numeroConta;

    private Cliente titular;
    private BigDecimal saldo;
    private Status statusConta;
    private LocalDate dataCriacao;
    private List<Transacao> historico;

    public Conta(Cliente titular) {
        Objects.requireNonNull(titular, "Erro: Titular nao pode ser nulo");
        idConta = new AtomicLong(0);
        this.titular = titular;
        this.numeroConta = idConta.incrementAndGet();
        this.saldo = BigDecimal.ZERO;
        this.statusConta = Status.ATIVA;
        this.dataCriacao = LocalDate.now();
        this.historico = new ArrayList<>();
    }

    protected void creditar(BigDecimal valor, TipoTransacao tipoTransacao) {
        Objects.requireNonNull(valor, "Erro: valor nulo e uma operacao invalida");
        if(valor.compareTo(BigDecimal.ZERO) <= 0) throw new DadoInvalidoException("Erro: valor Zero ou menor que Zero, insira outro valor");
        saldo = saldo.add(valor);
        historico.add(new Transacao(valor, tipoTransacao, saldo));
    }

    protected void debitar(BigDecimal valor, TipoTransacao tipoTransacao) {
        Objects.requireNonNull(valor, "Erro: valor nulo e uma operacao invalida");
        if(valor.compareTo(BigDecimal.ZERO) <= 0) throw new DadoInvalidoException("Erro: valor Zero ou menor que Zero, insira outro valor");
        saldo = saldo.subtract(valor);
        historico.add(new Transacao(valor, tipoTransacao, saldo));
    }

    public void depositar(BigDecimal valor) {
        creditar(valor, TipoTransacao.DEPOSITAR);
    }

    public abstract void sacar(BigDecimal valor);

    protected abstract BigDecimal calcularTaxaMensal();

    public BigDecimal consultarSaldo() {
        return saldo;
    }

    public void ativar() {
        statusConta = Status.ATIVA;
    }

    public void desativar() {
        statusConta = Status.DESATIVADA;
    }

    public void supender() {
        statusConta = Status.SUSPENSA;
    }

    public void cobrarTaxaMensal() {
        if(statusConta != Status.ATIVA)
            throw new OperacaoInvalidaException("Erro: Conta suspensa ou desativada");

        debitar(calcularTaxaMensal(), TipoTransacao.TAXA_MENSAL);
    }

    public long getNumeroConta() {
        return numeroConta;
    }

    public Cliente getTitular() {
        return titular;
    }

    public Status getStatusConta() {
        return statusConta;
    }

    public LocalDate getDataCriacao() {
        return dataCriacao;
    }

    public List<Transacao> getHistorico() {
        return Collections.unmodifiableList(historico);
    }

    @Override
    public String toString() {
        return "Conta{" +
                "numeroConta =" + numeroConta +
                "titular =" + getTitular() + "}";
    }
}
