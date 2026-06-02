package br.edu.dio.conta.model;

import java.time.LocalDate;

public class Conta {

    private TipoConta tipoConta;
    private TipoCliente tipoCliente;
    private LocalDate dataAbertura;
    private double saldo;

    public Conta(TipoConta tipoConta, TipoCliente tipoCliente, LocalDate dataAbertura, double saldoInicial) {
        this.tipoConta = tipoConta;
        this.tipoCliente = tipoCliente;
        this.dataAbertura = dataAbertura;
        this.saldo = saldoInicial;
    }

    public void sacar(double valor) {
        saldo -= valor;
        System.out.printf("Saque de R$ %.2f realizado. Saldo atual: R$ %.2f%n", valor, saldo);
    }

    public void depositar(double valor) {
        saldo += valor;
        System.out.printf("Depósito de R$ %.2f realizado. Saldo atual: R$ %.2f%n", valor, saldo);
    }

    public double calculaValorTarifaManutencao() {
        return 15.0;
    }

    public double getSaldo() {
        return saldo;
    }

    public TipoConta getTipoConta() {
        return tipoConta;
    }

    public TipoCliente getTipoCliente() {
        return tipoCliente;
    }

    public LocalDate getDataAbertura() {
        return dataAbertura;
    }
}
