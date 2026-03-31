package com.designPattern.factoryMethod.core;

public class GatewayPayPal implements IGatewayPagamento{
    @Override
    public String processarPagamento() {
        return "Pagamento processado utilizando via pay pal";
    }

    @Override
    public String estornar() {
        return "Estorno feito utilizando via pay pal";
    }
}
