package BancoDigital;

import java.util.ArrayList;
import java.util.List;

public abstract class Conta {
    private static int SEQUENCIAL = 1;

    protected int agencia;
    protected int numero;
    protected double saldo;
    protected Cliente cliente;
    protected List<Transacao> transacoes;

    public Conta(Cliente cliente, int agencia) {
        this.agencia = agencia;
        this.numero = SEQUENCIAL++;
        this.cliente = cliente;
        this.transacoes = new ArrayList<>();
    }

    public void sacar(double valor) throws BancoException {
        if (valor <= 0) {
            throw new BancoException("Valor de saque deve ser positivo");
        }

        if (saldo < valor) {
            throw new BancoException("Saldo insuficiente para saque");
        }

        saldo -= valor;
        transacoes.add(new Transacao("SAQUE", -valor, "Saque em conta"));
        System.out.println("Saque de R$ " + valor + " realizado com sucesso!");
    }

    public void depositar(double valor) throws BancoException {
        if (valor <= 0) {
            throw new BancoException("Valor de depósito deve ser positivo");
        }

        saldo += valor;
        transacoes.add(new Transacao("DEPÓSITO", valor, "Depósito em conta"));
        System.out.println("Depósito de R$ " + valor + " realizado com sucesso!");
    }

    public void transferir(double valor, Conta contaDestino) throws BancoException {
        if (this == contaDestino) {
            throw new BancoException("Não é possível transferir para a mesma conta");
        }

        this.sacar(valor);
        contaDestino.depositar(valor);
        transacoes.add(new Transacao("TRANSFERÊNCIA", -valor,
                "Transferência para conta " + contaDestino.numero));
        System.out.println("Transferência de R$ " + valor + " para conta " +
                contaDestino.numero + " realizada com sucesso!");
    }

    public void imprimirExtrato() {
        System.out.println("\n=== EXTRATO BANCÁRIO ===");
        System.out.println("Agência: " + agencia);
        System.out.println("Conta: " + numero);
        System.out.println("Cliente: " + cliente.getNome());
        System.out.println("Saldo: R$ " + String.format("%.2f", saldo));
        System.out.println("\n--- Histórico de Transações ---");

        if (transacoes.isEmpty()) {
            System.out.println("Nenhuma transação realizada.");
        } else {
            for (Transacao t : transacoes) {
                System.out.println(t);
            }
        }

        System.out.println("===============================");
    }

    // Método abstrato para ser implementado pelas subclasses
    public abstract void aplicarRendimentos();

    // Getters
    public int getAgencia() { return agencia; }
    public int getNumero() { return numero; }
    public double getSaldo() { return saldo; }
    public Cliente getCliente() { return cliente; }
}
