package br.edu.dio.conta.aspect;

import br.edu.dio.conta.exception.SaldoInsuficienteException;
import br.edu.dio.conta.model.Conta;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;

/**
 * Aspecto transversal: antes de qualquer saque, verifica se há saldo disponível.
 * A regra não fica duplicada em Conta, ContaPoupanca ou ContaInvestimento.
 */
@Aspect
public class VerificacaoSaldoAspect {

    @Before("execution(* br.edu.dio.conta.model.Conta+.sacar(..)) && args(valor)")
    public void verificarSaldoDisponivel(JoinPoint joinPoint, double valor) {
        Conta conta = (Conta) joinPoint.getTarget();

        if (valor <= 0) {
            throw new IllegalArgumentException("O valor do saque deve ser maior que zero.");
        }

        if (conta.getSaldo() < valor) {
            throw new SaldoInsuficienteException(conta.getSaldo(), valor);
        }

        System.out.println("[Aspecto] Saldo verificado com sucesso antes do saque.");
    }
}
