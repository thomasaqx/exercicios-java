package ex2;

public class ContaBancaria {
    private String numeroConta;
    private String Titular;
    private double saldo;

    //construtor padrão
    public ContaBancaria() {
        this.numeroConta = null;
        this.Titular = null;
        this.saldo = 0.0;
    }

    public void setNumeroConta(String numeroConta) {
        this.numeroConta = numeroConta;
    }

    public void setTitular(String titular) {
        Titular = titular;
    }

    public String getNumeroConta() {
        return numeroConta;
    }

    public String getTitular() {
        return Titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double valor) {
        this.saldo += valor;
        System.out.println("Depósito de R$ " + valor + " realizado!");
    }

    public void sacar(double valor) {
        if (valor <= 0.0) {
            System.out.println("impossível sacar um valor menor ou igual a 0");
        } else if (valor > this.saldo) {
            System.out.println("O valor não pode ser maior que o saldo");
        } else {
            this.saldo -= valor;
            System.out.println("Saque de R$: " + valor + " realizado!");
            System.out.println(this.saldo);
        }
    }

    public String exibirDados() {
        return "Titular da conta: " + this.Titular + "\n"
                + "Número da conta: " + this.numeroConta + "\n"
                + "Saldo da conta: " + this.saldo;
    }
}
