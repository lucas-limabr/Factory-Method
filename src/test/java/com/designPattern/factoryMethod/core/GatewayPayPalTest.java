package com.designPattern.factoryMethod.core;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GatewayPayPalTest {

    @BeforeEach
    void setUp() {
    }

    @Test
    @DisplayName("Deve processar o pagamento utilizando pay pal")
    void processarPagamento() {

        String expected = "Pagamento processado utilizando via pay pal";
        assertEquals(expected, GatewayFactory.obterGateway("PayPal").processarPagamento());
    }

    @Test
    @DisplayName("Deve estornar o pagamento utilizando pay pal")
    void estornar() {

        String expected = "Estorno feito utilizando via pay pal";
        assertEquals(expected, GatewayFactory.obterGateway("PayPal").estornar());
    }
}