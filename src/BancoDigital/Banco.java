package BancoDigital;

import java.util.ArrayList;
import java.util.List;

public class Banco {
    private String nome;
    private List<Conta> contas;

    public Banco(String nome) {
        this.nome = nome;
        this.contas = new ArrayList<>();
    }

    public void adicionarConta(Conta conta) {
        contas.add(conta);
        System.out.println("Conta " + conta.getNumero() + " adicionada ao banco.");
    }

    public void listarContas() {
        System.out.println("\n=== CONTAS DO BANCO " + nome.toUpperCase() + " ===");
        for (Conta conta : contas) {
            System.out.println("Ag " + conta.getAgencia() + " CC " + conta.getNumero() +
                    " - " + conta.getCliente().getNome() +
                    " - Saldo: R$ " + String.format("%.2f", conta.getSaldo()));
        }
        System.out.println("==================================");
    }

    public Conta buscarConta(int numeroConta) throws BancoException {
        for (Conta conta : contas) {
            if (conta.getNumero() == numeroConta) {
                return conta;
            }
        }
        throw new BancoException("Conta não encontrada: " + numeroConta);
    }

    public void aplicarRendimentosTodasContas() {
        System.out.println("\nAplicando rendimentos em todas as contas...");
        for (Conta conta : contas) {
            conta.aplicarRendimentos();
        }
    }
}