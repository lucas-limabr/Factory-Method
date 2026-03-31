package com.designPattern.factoryMethod.core;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GatewayFactoryTest {

    @BeforeEach
    void setUp() {
    }

    @Test
    @DisplayName("Deve retornar uma exceção para Gateway inválido")
    void obterGateway() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> GatewayFactory.obterGateway("Boleto")
        );

        assertEquals("Gateway de pagamento inexistente", exception.getMessage());
    }
}