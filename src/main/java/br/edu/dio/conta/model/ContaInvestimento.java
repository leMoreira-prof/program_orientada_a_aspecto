package br.edu.dio.conta.model;

import java.time.LocalDate;

public class ContaInvestimento extends Conta {

    public ContaInvestimento(TipoCliente tipoCliente, LocalDate dataAbertura, double saldoInicial) {
        super(TipoConta.INVESTIMENTO, tipoCliente, dataAbertura, saldoInicial);
    }

    @Override
    public double calculaValorTarifaManutencao() {
        return 35.0;
    }
}
