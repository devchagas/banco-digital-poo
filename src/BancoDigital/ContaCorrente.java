package BancoDigital;

public class ContaCorrente extends Conta implements Tributavel {
    private double limiteChequeEspecial;
    private static final double TAXA_MANUTENCAO = 12.50;

    public ContaCorrente(Cliente cliente, int agencia, double limiteChequeEspecial) {
        super(cliente, agencia);
        this.limiteChequeEspecial = limiteChequeEspecial;
    }

    @Override
    public void sacar(double valor) throws BancoException {
        if (valor <= 0) {
            throw new BancoException("Valor de saque deve ser positivo");
        }

        if (saldo + limiteChequeEspecial < valor) {
            throw new BancoException("Saldo e limite de cheque especial insuficientes");
        }

        saldo -= valor;
        transacoes.add(new Transacao("SAQUE", -valor, "Saque em conta corrente"));
        System.out.println("Saque de R$ " + valor + " realizado com sucesso!");
    }

    @Override
    public double calcularTributo() {
        // Tributo de 0.5% sobre o saldo negativo (se houver)
        return saldo < 0 ? Math.abs(saldo) * 0.005 : 0;
    }

    @Override
    public void aplicarRendimentos() {
        // Conta corrente não aplica rendimentos
        System.out.println("Conta corrente não possui rendimentos.");
    }

    public void cobrarTaxaManutencao() throws BancoException {
        if (saldo < TAXA_MANUTENCAO) {
            throw new BancoException("Saldo insuficiente para cobrança da taxa de manutenção");
        }

        saldo -= TAXA_MANUTENCAO;
        transacoes.add(new Transacao("TAXA", -TAXA_MANUTENCAO,
                "Taxa de manutenção mensal"));
        System.out.println("Taxa de manutenção de R$ " + TAXA_MANUTENCAO + " cobrada.");
    }

    public double getLimiteChequeEspecial() {
        return limiteChequeEspecial;
    }
}
