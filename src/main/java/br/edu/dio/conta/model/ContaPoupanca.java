package br.edu.dio.conta.model;

import java.time.LocalDate;

public class ContaPoupanca extends Conta {

    public ContaPoupanca(TipoCliente tipoCliente, LocalDate dataAbertura, double saldoInicial) {
        super(TipoConta.POUPANCA, tipoCliente, dataAbertura, saldoInicial);
    }

    @Override
    public double calculaValorTarifaManutencao() {
        return 0.0;
    }
}
