package ex5;

public class Boleto implements FormaPagamento{
    @Override
    public void processarPagamento(double valor) {
        System.out.println("Pagamento de R$" + valor+ " processado via boleto");
    }
}
