package com.designPattern.factoryMethod.core;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GatewayCartaoCreditoTest {

    @BeforeEach
    void setUp() {
    }

    @Test
    @DisplayName("Deve processar o pagamento utilizando cartão de crédito")
    void processarPagamento() {

        String expected = "Pagamento processado utilizando via cartão de crédito";
        assertEquals(expected, GatewayFactory.obterGateway("CartaoCredito").processarPagamento());
    }

    @Test
    @DisplayName("Deve estornar o pagamento utilizando cartão de crédito")
    void estornar() {

        String expected = "Estorno feito utilizando via cartão de crédito";
        assertEquals(expected, GatewayFactory.obterGateway("CartaoCredito").estornar());
    }
}