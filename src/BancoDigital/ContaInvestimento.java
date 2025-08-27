package BancoDigital;

public class ContaInvestimento extends Conta implements Tributavel {
    private static final double TAXA_RENDIMENTO = 0.01; // 1% ao mês
    private static final double TAXA_ADMINISTRACAO = 0.001; // 0.1% ao mês

    public ContaInvestimento(Cliente cliente, int agencia) {
        super(cliente, agencia);
    }

    @Override
    public void aplicarRendimentos() {
        double rendimento = saldo * TAXA_RENDIMENTO;
        double taxaAdmin = saldo * TAXA_ADMINISTRACAO;

        if (rendimento > 0) {
            saldo += rendimento;
            saldo -= taxaAdmin;

            transacoes.add(new Transacao("RENDIMENTO", rendimento,
                    "Rendimentos da conta investimento"));
            transacoes.add(new Transacao("TAXA", -taxaAdmin,
                    "Taxa de administração"));

            System.out.println("Rendimento de R$ " + String.format("%.2f", rendimento) +
                    " aplicado na conta investimento.");
            System.out.println("Taxa de administração de R$ " +
                    String.format("%.2f", taxaAdmin) + " cobrada.");
        }
    }

    @Override
    public double calcularTributo() {
        // Tributo de 15% sobre os rendimentos (simplificado)
        return saldo * TAXA_RENDIMENTO * 0.15;
    }
}