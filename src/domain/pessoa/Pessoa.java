package domain.pessoa;

import exception.DadoInvalidoException;

import java.time.LocalDate;
import java.time.Period;
import java.util.Objects;


public abstract class Pessoa {

    private String nome;
    private String cpf;
    private LocalDate dataNascimento;
    private String email;
    private String telefone;
    private int idade;

    public Pessoa(String nome, String cpf, LocalDate dataNascimeto) {
        this.nome = validarNome(nome);
        this.cpf = validarCpf(cpf);
        this.dataNascimento = validarDataNascimento(dataNascimeto);
    }

    protected boolean verificarChar(String character) {
        boolean resultado = false;
        for(int i = 0; i < character.length(); i++) {
            char c = character.charAt(i);
            if(Character.isDigit(c)) {
                resultado = true;
            }
        }
        return resultado;
    }

    private String validarNome(String nome) {
        Objects.requireNonNull(nome, "Nao pode ser nulo");
        if (verificarChar(nome)) throw new DadoInvalidoException("Erro: nome nao pode ter digito");
        if(nome.length() >= 35) throw new DadoInvalidoException("Erro: nome excedo o numero de caracteres");
        return nome;
    }

    private String validarCpf(String cpf) {
        Objects.requireNonNull(cpf, "Nao pode ser nulo");
        if (!verificarChar(cpf)) throw new DadoInvalidoException("Erro: cpf invalido");
        if(cpf.length() < 14 || cpf.length() > 14) throw new DadoInvalidoException("Erro: cpf invalido");
        return cpf;
    }

    private LocalDate validarDataNascimento(LocalDate dataNascimento) {
        Objects.requireNonNull(dataNascimento, "Nao pode ser nulo");
        if(dataNascimento.isAfter(LocalDate.now())) throw new DadoInvalidoException("Erro: Data de nascimetno invalida");
        return dataNascimento;
    }


    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public int getIdade() {
        return Period.between(getDataNascimento(), LocalDate.now()).getYears();
    }
    public String getEmail() {
        return email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setEmail(String email) {
        String regex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\\\.[a-zA-Z]{2,}$";
        if(email.matches(regex)) {
            throw new RuntimeException("email invalido");
        }
        this.email = email;
    }

    public void setTelefone(String telefone) {

        String regex = "^\\\\(\\\\d{2}\\\\) \\\\d{4,5}-\\\\d{4}$";

        if(!verificarChar(telefone) || telefone.matches(regex)) {
            throw new RuntimeException("numero de telefone invalido");
        }

        this.telefone = telefone;
    }



    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Pessoa pessoa = (Pessoa) o;
        return getIdade() == pessoa.getIdade() &&
                Objects.equals(nome, pessoa.nome) &&
                Objects.equals(cpf, pessoa.cpf) &&
                Objects.equals(dataNascimento, pessoa.dataNascimento) &&
                Objects.equals(email, pessoa.email) &&
                Objects.equals(telefone, pessoa.telefone);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome,
                cpf,
                dataNascimento,
                email,
                telefone,
                getIdade());
    }

    @Override
    public String toString() {
        return String.format("NOME: %s%n" +
                          "CPF: %s%n" +
                          "DATA DE NASCIMENTO: %s%n" +
                          "IDADE: %d%n" +
                          "EMAIL: %s%n" +
                          "TELEFONE: %s%n", nome, cpf, dataNascimento, getIdade(), email, telefone);
    }
}
