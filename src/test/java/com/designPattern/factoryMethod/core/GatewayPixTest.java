package com.designPattern.factoryMethod.core;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GatewayPixTest {

    @BeforeEach
    void setUp() {
    }

    @Test
    @DisplayName("Deve processar o pagamento utilizando pix")
    void processarPagamento() {

        String expected = "Pagamento processado via pix";
        assertEquals(expected, GatewayFactory.obterGateway("Pix").processarPagamento());
    }

    @Test
    @DisplayName("Deve estornar o pagamento utilizando pix")
    void estornar() {

        String expected = "Estorno feito via pix";
        assertEquals(expected, GatewayFactory.obterGateway("Pix").estornar());
    }
}