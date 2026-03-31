package com.designPattern.factoryMethod;

import com.designPattern.factoryMethod.core.GatewayFactory;
import com.designPattern.factoryMethod.core.IGatewayPagamento;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FactoryMethodApplication {

	public static void main(String[] args) {

        //SpringApplication.run(FactoryMethodApplication.class, args);

        IGatewayPagamento gatewayFactory = GatewayFactory.obterGateway("Pix");
        IGatewayPagamento gatewayFactory2 = GatewayFactory.obterGateway("CartaoCredito");
        IGatewayPagamento gatewayFactory3 = GatewayFactory.obterGateway("PayPal");

        System.out.println(gatewayFactory.processarPagamento());
        System.out.println(gatewayFactory2.processarPagamento());
        System.out.println(gatewayFactory3.processarPagamento());
	}

}
