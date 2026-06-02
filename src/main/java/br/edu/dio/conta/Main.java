package br.edu.dio.conta;

import br.edu.dio.conta.exception.SaldoInsuficienteException;
import br.edu.dio.conta.model.ContaInvestimento;
import br.edu.dio.conta.model.ContaPoupanca;
import br.edu.dio.conta.model.TipoCliente;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {
        ContaPoupanca poupanca = new ContaPoupanca(
                TipoCliente.PESSOA_FISICA,
                LocalDate.of(2024, 1, 10),
                500.0);

        ContaInvestimento investimento = new ContaInvestimento(
                TipoCliente.PESSOA_FISICA,
                LocalDate.of(2024, 3, 15),
                1200.0);

        System.out.println("=== Conta Poupança ===");
        System.out.printf("Tarifa de manutenção: R$ %.2f%n", poupanca.calculaValorTarifaManutencao());
        poupanca.depositar(200.0);
        executarSaque(poupanca, 300.0);
        executarSaque(poupanca, 500.0);

        System.out.println("\n=== Conta Investimento ===");
        System.out.printf("Tarifa de manutenção: R$ %.2f%n", investimento.calculaValorTarifaManutencao());
        executarSaque(investimento, 400.0);
        executarSaque(investimento, 2000.0);
    }

    private static void executarSaque(br.edu.dio.conta.model.Conta conta, double valor) {
        try {
            conta.sacar(valor);
        } catch (SaldoInsuficienteException e) {
            System.out.println("[Bloqueado] " + e.getMessage());
        }
    }
}
