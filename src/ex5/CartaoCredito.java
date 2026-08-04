package ex5;

public class CartaoCredito implements  FormaPagamento{
    @Override
    public void processarPagamento(double valor) {
        System.out.println("Pagamento de R$" + valor + " processado no cartão de crédito");
    }
}
