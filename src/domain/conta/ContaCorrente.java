package domain.conta;

import java.math.BigDecimal;
import java.time.LocalDate;

import exception.SaldoInsuficienteException;
import domain.transacao.TipoTransacao;
import domain.pessoa.Cliente;

public class ContaCorrente extends Conta {

    private final BigDecimal limiteDeCredito;
    private final BigDecimal taxaManutencao;

    public ContaCorrente(Cliente titular) {
        super(titular);

        this.limiteDeCredito = new BigDecimal("100");
        this.taxaManutencao = new BigDecimal("75");
    }

    @Override
    public void sacar(BigDecimal valor) {

        BigDecimal saldoLimiteDeCredito = consultarSaldo().add(limiteDeCredito);

        if(valor.compareTo(saldoLimiteDeCredito) > 0) {
            throw new SaldoInsuficienteException("Erro: sem saldo e sem limite de credito");
        }

        debitar(valor,TipoTransacao.SACAR);
    }

    public void cobrarTaxaManutencao() {

        LocalDate dataCobrarTaxa =  super.getDataCriacao().plusMonths(1).plusDays(1);

        Boolean cobraTaxa = super.getDataCriacao().isAfter(dataCobrarTaxa);

        if(cobraTaxa) {
            creditar(taxaManutencao, TipoTransacao.TAXA_MENSAL);
            dataCobrarTaxa = dataCobrarTaxa.plusMonths(1).plusDays(1);
        }
    }

    @Override
    public BigDecimal calcularTaxaMensal() {
        return taxaManutencao;
    }
}
