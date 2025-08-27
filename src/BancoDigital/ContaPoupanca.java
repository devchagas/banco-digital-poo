package BancoDigital;

public class ContaPoupanca extends Conta {
    private static final double TAXA_RENDIMENTO = 0.005; // 0.5% ao mês

    public ContaPoupanca(Cliente cliente, int agencia) {
        super(cliente, agencia);
    }

    @Override
    public void aplicarRendimentos() {
        double rendimento = saldo * TAXA_RENDIMENTO;
        if (rendimento > 0) {
            saldo += rendimento;
            transacoes.add(new Transacao("RENDIMENTO", rendimento,
                    "Aplicação de rendimentos poupança"));
            System.out.println("Rendimento de R$ " + String.format("%.2f", rendimento) +
                    " aplicado na conta poupança.");
        }
    }
}
