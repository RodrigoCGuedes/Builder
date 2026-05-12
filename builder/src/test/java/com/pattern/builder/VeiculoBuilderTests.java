package com.pattern.builder;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class VeiculoBuilderTests {

    @Test
    void deveRetornarExcecaoParaVeiculoSemChassi() {
        VeiculoBuilder builder = new VeiculoBuilder();

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            builder.setMarca("Toyota")
                    .setModelo("Corolla")
                    .build();
        });

        assertEquals("Chassi inválido", exception.getMessage());
    }

    @Test
    void deveRetornarExcecaoParaVeiculoSemMarca() {
        VeiculoBuilder builder = new VeiculoBuilder();

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            builder.setChassi("9BWZZZ37ZHT000001")
                    .setModelo("Corolla")
                    .build();
        });

        assertEquals("Marca inválida", exception.getMessage());
    }

    @Test
    void deveRetornarExcecaoParaVeiculoSemModelo() {
        VeiculoBuilder builder = new VeiculoBuilder();

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            builder.setChassi("9BWZZZ37ZHT000001")
                    .setMarca("Toyota")
                    .build();
        });

        assertEquals("Modelo inválido", exception.getMessage());
    }

    @Test
    void deveRetornarVeiculoValidoComAtributosOpcionais() {
        VeiculoBuilder builder = new VeiculoBuilder();
        Veiculo veiculo = builder
                .setChassi("9BWZZZ37ZHT000001")
                .setMarca("Toyota")
                .setModelo("Corolla")
                .setCor("Prata")
                .setAnoFabricacao(2023)
                .setBlindado(true)
                .build();

        assertNotNull(veiculo);
        assertEquals("9BWZZZ37ZHT000001", veiculo.getChassi());
        assertEquals("Toyota", veiculo.getMarca());
        assertEquals("Corolla", veiculo.getModelo());
        assertEquals("Prata", veiculo.getCor());
        assertEquals(2023, veiculo.getAnoFabricacao());
        assertTrue(veiculo.isBlindado());
    }
}