package com.poo2tri.enums;

public enum Ambiente {
    DEV("Desenvolvimento"),
    HOMOLOG("Homologação"),
    PROD("Produção");

    private String descricao;

    Ambiente(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
