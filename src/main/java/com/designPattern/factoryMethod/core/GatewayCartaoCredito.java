package com.designPattern.factoryMethod.core;

public class GatewayCartaoCredito implements IGatewayPagamento{
    @Override
    public String processarPagamento() {
        return "Pagamento processado utilizando via cartão de crédito";
    }

    @Override
    public String estornar() {
        return "Estorno feito utilizando via cartão de crédito";
    }
}
