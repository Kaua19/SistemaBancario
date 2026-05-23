package domain.conta;

import domain.pessoa.Cliente;
import domain.transacao.TipoTransacao;
import exception.SaldoInsuficienteException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

public class ContaPoupanca extends Conta {

    private final BigDecimal taxaRendimento = new BigDecimal("0.007");
    private final BigDecimal taxaMensal = new BigDecimal("0.002");
    private LocalDate dataDeposito;


    public ContaPoupanca(Cliente titular) {
        super(titular);
    }

    @Override
    public void depositar(BigDecimal valor) {
        dataDeposito = LocalDate.now();
        Objects.requireNonNull(dataDeposito, "Erro: Data de deposito nao pode ser nula");
        Objects.requireNonNull(valor, "Erro: nao pode depositar valor nulo");
        creditar(valor, TipoTransacao.DEPOSITAR);
    }

    public BigDecimal calcularRedimento() {
        BigDecimal redimento = consultarSaldo()
                               .multiply(taxaRendimento);

        return redimento;
    }

    public void depositarRendimentos() {

        LocalDate dateDepositarRendimento = dataDeposito.plusMonths(1).plusDays(1);

        Boolean rendido = dataDeposito.isAfter(dateDepositarRendimento);

        boolean saldoPositivo = super.consultarSaldo().compareTo(BigDecimal.ZERO) > 0;

        if(rendido && saldoPositivo) {
            creditar(calcularRedimento(), TipoTransacao.RENDIMENTO);
           dateDepositarRendimento = dateDepositarRendimento.plusMonths(1).plusDays(1);
        }

    }

    @Override
    public void sacar(BigDecimal valor) {
        Objects.requireNonNull(valor, "Erro: voce nao pode sacar um valor nulo");
        if(valor.compareTo(consultarSaldo()) > 0 ) {
            throw new SaldoInsuficienteException("Erro: saldo poupanca insuficiente");
        }
        debitar(valor, TipoTransacao.SACAR);
    }

    @Override
    protected BigDecimal calcularTaxaMensal() {
        return taxaMensal;
    }

    public LocalDate getDataDeposito() {
        return dataDeposito;
    }

    public void setDataDeposito(LocalDate dataDeposito) {
        this.dataDeposito = dataDeposito;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ContaPoupanca that = (ContaPoupanca) o;
        return Objects.equals(taxaRendimento, that.taxaRendimento) && Objects.equals(taxaMensal, that.taxaMensal) && Objects.equals(dataDeposito, that.dataDeposito);
    }

    @Override
    public int hashCode() {
        return Objects.hash(taxaRendimento, taxaMensal, dataDeposito);
    }

    @Override
    public String toString() {
        return "ContaPoupanca{" +
                "taxaRendimento =" + taxaRendimento +
                ", taxaMensal =" + taxaMensal +
                ", dataDeposito =" + dataDeposito +
                '}';
    }
}
