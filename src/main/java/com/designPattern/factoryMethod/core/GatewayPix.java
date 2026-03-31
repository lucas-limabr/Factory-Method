package com.designPattern.factoryMethod.core;

public class GatewayPix implements IGatewayPagamento{
    @Override
    public String processarPagamento() {
        return "Pagamento processado via pix";
    }

    @Override
    public String estornar() {
        return "Estorno feito via pix";
    }
}
