package domain.conta;

import domain.pessoa.Cliente;
import domain.transacao.TipoTransacao;
import exception.SaldoInsuficienteException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

public class ContaInvestimentos extends Conta {

    private final BigDecimal taxaMensal = new BigDecimal("0.03");
    private LocalDate dataDeposito;

    public ContaInvestimentos(Cliente titular) {
        super(titular);
    }

    @Override
    public void depositar(BigDecimal valor) {
        dataDeposito = LocalDate.now();
        Objects.requireNonNull(valor, "Erro: deposito nao pode ser nulo");
        super.depositar(valor);
    }

    @Override
    public void sacar(BigDecimal valor) {
        Objects.requireNonNull(valor, "Erro: voce nao pode sacar um valor nulo");
        if(valor.compareTo(consultarSaldo()) > 0 ) {
            throw new SaldoInsuficienteException("Erro: sem saldo em investimentos insuficiente");
        }
        debitar(valor, TipoTransacao.SACAR);
    }

    @Override
    protected BigDecimal calcularTaxaMensal() {
        return taxaMensal;
    }

    public void cobrarTaxa() {

        LocalDate dataCobraTaxa = dataDeposito.plusMonths(1).plusDays(1);

        boolean cobraMes = dataDeposito.isAfter(dataCobraTaxa);

        boolean saldoPositivo = super.consultarSaldo().compareTo(BigDecimal.ZERO) > 0;

        if(cobraMes && saldoPositivo) {
            creditar(taxaMensal, TipoTransacao.TAXA_MENSAL);
            dataCobraTaxa = dataCobraTaxa.plusMonths(1).plusDays(1);
        }
    }

}
