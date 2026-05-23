package domain.pessoa;

import exception.DadoInvalidoException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Period;

public class Funcionario extends Pessoa {

    private String matricula;
    private String cargo;
    private BigDecimal salario;
    private LocalDate dataAdmissao;

    public Funcionario(String nome, String cpf, LocalDate dataNascimeto,
                       String matricula, String cargo, BigDecimal salario) {
        super(nome, cpf, dataNascimeto);

        this.matricula = validarMatricula(matricula);
        this.cargo = cargo;
        this.salario = salario;
    }

    private String validarMatricula(String matricula) {
        if(!verificarChar(matricula)) throw new DadoInvalidoException("Erro: matricula invalida");
        return matricula;
    }

    public BigDecimal calcularBonus(BigDecimal salario, BigDecimal bonus) {
        return salario.add(bonus);
    }

    public int tempoServico() {
        return Period.between(getDataAdmissao(), LocalDate.now()).getYears();
    }

    public String getMatricula() {
        return matricula;
    }

    public String getCargo() {
        return cargo;
    }

    public BigDecimal getSalario() {
        return salario;
    }

    public LocalDate getDataAdmissao() {
        return dataAdmissao;
    }

}
