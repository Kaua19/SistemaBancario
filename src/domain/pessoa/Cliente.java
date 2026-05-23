package domain.pessoa;

import domain.conta.Conta;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Cliente extends Pessoa {

    private List<Conta> contas;
    private LocalDate dataRelaciomanto;
    private BigDecimal limiteCredito;

    public Cliente(String nome, String cpf, LocalDate dataNascimeto) {
        super(nome, cpf, dataNascimeto);
    }

    public List<Conta> adcionarConta(Conta conta) {
        Objects.requireNonNull(conta, "Erro: nao pode ser nulo");
        contas.add(conta);
        return contas;
    }

    public List<Conta> getContas() {
        return Collections.unmodifiableList(contas);
    }
}
