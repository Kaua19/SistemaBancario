import domain.conta.Conta;
import domain.conta.ContaCorrente;
import domain.conta.ContaPoupanca;
import domain.pessoa.Cliente;


import java.math.BigDecimal;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        LocalDate dataNascimento = LocalDate.of(2004, 12, 2);
        Cliente kaua = new Cliente("Kaua", "124.272.727.89", dataNascimento);

        Conta contaCorrente = new ContaCorrente(kaua);
        Conta contaPoupanca = new ContaCorrente(kaua);
        Conta contaInvestimento = new ContaCorrente(kaua);

        System.out.println("Teste Conta Corrente");
        contaCorrente.ativar();
        contaCorrente.depositar(new BigDecimal("1000"));
        contaCorrente.sacar(new BigDecimal("700"));
        contaCorrente.cobrarTaxaMensal();
        System.out.println(contaCorrente.getHistorico());

        System.out.println();
        System.out.println("Teste Conta poupanca");
        contaPoupanca.ativar();
        contaPoupanca.depositar(new BigDecimal("1000"));
        contaPoupanca.sacar(new BigDecimal("342"));
        contaPoupanca.cobrarTaxaMensal();
        System.out.println(contaPoupanca.getHistorico());

        System.out.println();
        System.out.println("Teste Conta Investimento");
        contaInvestimento.ativar();
        contaInvestimento.depositar(new BigDecimal("2000"));
        contaInvestimento.sacar(new BigDecimal("1200"));
        contaInvestimento.cobrarTaxaMensal();
        System.out.println(contaInvestimento.getHistorico());





    /*    3. Criar método estático ou em service
      → atribuirGerente(Cliente cliente, Gerente gerente)
      → atualiza os dois lados da associação
        


    }
}