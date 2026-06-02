package br.edu.dio.conta.exception;

public class SaldoInsuficienteException extends RuntimeException {

    public SaldoInsuficienteException(double saldo, double valorSaque) {
        super(String.format(
                "Saldo insuficiente. Disponível: R$ %.2f | Tentativa de saque: R$ %.2f",
                saldo,
                valorSaque));
    }
}
