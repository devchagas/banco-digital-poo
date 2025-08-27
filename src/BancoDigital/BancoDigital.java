package BancoDigital;

import java.util.ArrayList;
import java.util.List;

public class BancoDigital {
    public static void main(String[] args) {
        try {

            Banco banco = new Banco("Digital Innovation One");

            Cliente cliente1 = new Cliente("João Silva", "123.456.789-00");
            Cliente cliente2 = new Cliente("Maria Santos", "987.654.321-00");
            Cliente cliente3 = new Cliente("Pedro Costa", "456.789.123-00");

            Conta cc1 = new ContaCorrente(cliente1, 1, 1000);
            Conta cp1 = new ContaPoupanca(cliente1, 1);
            Conta ci1 = new ContaInvestimento(cliente2, 1);
            Conta cc2 = new ContaCorrente(cliente3, 1, 500);

            banco.adicionarConta(cc1);
            banco.adicionarConta(cp1);
            banco.adicionarConta(ci1);
            banco.adicionarConta(cc2);

            System.out.println("\n=== REALIZANDO OPERAÇÕES BANCÁRIAS ===");

            cc1.depositar(2000);
            cp1.depositar(1000);
            ci1.depositar(5000);
            cc2.depositar(800);

            cc1.sacar(500);
            cc2.sacar(200);

            cc1.transferir(300, cp1);
            ci1.transferir(1000, cc2);

            cc1.sacar(2300);

            banco.aplicarRendimentosTodasContas();

            banco.listarContas();

            cc1.imprimirExtrato();
            cp1.imprimirExtrato();

            System.out.println("\n=== CÁLCULO DE TRIBUTOS ===");
            List<Tributavel> tributaveis = new ArrayList<>();
            tributaveis.add((Tributavel) cc1);
            tributaveis.add((Tributavel) ci1);

            for (Tributavel tributavel : tributaveis) {
                double tributo = tributavel.calcularTributo();
                System.out.println("Tributo a pagar: R$ " + String.format("%.2f", tributo));
            }

        } catch (BancoException e) {
            System.err.println("Erro bancário: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Erro inesperado: " + e.getMessage());
        }
    }
}