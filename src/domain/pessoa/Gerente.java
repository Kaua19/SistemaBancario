package domain.pessoa;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

public class Gerente extends Funcionario {

    private List<Cliente> carteiraClientes;
    private BigDecimal limiteAprovacao;

    public Gerente(String nome, String cpf, LocalDate dataNascimeto,
                   String matricula, String cargo, BigDecimal salario) {

        super(nome, cpf, dataNascimeto, matricula, cargo, salario);

        this.limiteAprovacao = limiteAprovacao;
        this.carteiraClientes = carteiraClientes;
    }

    public List<Cliente> getCarteiraClientes() {
        return carteiraClientes;
    }

    public void adcionarCliente(Cliente cliente) {
        Objects.requireNonNull(cliente, "Erro: valor nao pode ser nulo");
        carteiraClientes.add(cliente);
    }

    public void removerCliente(Cliente cliente) {
        carteiraClientes.remove(cliente);
    }

    public boolean aprovarCredito() {
        boolean aprovacao = false;
        if(getSalario().compareTo(limiteAprovacao) < 0) aprovacao = true;
        return aprovacao;
    }

    public BigDecimal getLimiteAprovacao() {
        return limiteAprovacao;
    }

    public void setLimiteAprovacao(BigDecimal limiteAprovacao) {
        this.limiteAprovacao = limiteAprovacao;
    }
}
