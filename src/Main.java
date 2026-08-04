import ex5.Boleto;
import ex5.CartaoCredito;
import ex5.FormaPagamento;
import ex5.Pix;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<FormaPagamento> listaPagamentos = new ArrayList<>();
        listaPagamentos.add(new CartaoCredito());
        listaPagamentos.add(new Pix());
        listaPagamentos.add(new Boleto());

        for (FormaPagamento fp : listaPagamentos) {
            fp.processarPagamento(150.00);
        }
    }
}
