package com.pattern.builder;

public class VeiculoBuilder {

    private Veiculo veiculo;

    public VeiculoBuilder() {
        this.veiculo = new Veiculo();
    }

    public Veiculo build() {
        if (veiculo.getChassi().trim().isEmpty()) {
            throw new IllegalArgumentException("Chassi inválido");
        }
        if (veiculo.getMarca().trim().isEmpty()) {
            throw new IllegalArgumentException("Marca inválida");
        }
        if (veiculo.getModelo().trim().isEmpty()) {
            throw new IllegalArgumentException("Modelo inválido");
        }
        return veiculo;
    }

    public VeiculoBuilder setChassi(String chassi) {
        veiculo.setChassi(chassi);
        return this;
    }

    public VeiculoBuilder setMarca(String marca) {
        veiculo.setMarca(marca);
        return this;
    }

    public VeiculoBuilder setModelo(String modelo) {
        veiculo.setModelo(modelo);
        return this;
    }

    public VeiculoBuilder setCor(String cor) {
        veiculo.setCor(cor);
        return this;
    }

    public VeiculoBuilder setAnoFabricacao(int anoFabricacao) {
        veiculo.setAnoFabricacao(anoFabricacao);
        return this;
    }

    public VeiculoBuilder setBlindado(boolean blindado) {
        veiculo.setBlindado(blindado);
        return this;
    }
}