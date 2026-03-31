package com.designPattern.factoryMethod.core;

public class GatewayFactory {

    public static IGatewayPagamento obterGateway(String gateway) {
        Object object = null;

        try {
            Class<?> classe = Class.forName("com.designPattern.factoryMethod.core.Gateway" + gateway);

            object = classe.getDeclaredConstructor().newInstance();
        } catch (Exception e) {
            throw new IllegalArgumentException("Gateway de pagamento inexistente");
        }

        if (!(object instanceof IGatewayPagamento)) {
            throw new IllegalArgumentException("Gateway de pagamento inexistente");
        }

        return (IGatewayPagamento) object;
    }
}
