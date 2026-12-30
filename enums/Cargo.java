package com.bruno.projetos.folha_pagamento.enums;


import java.math.BigDecimal;

public enum Cargo {

    ESTAGIARIO(new BigDecimal("1621.00"), false),
    ASSISTENTE_ADMINISTRATIVO(new BigDecimal("2200.00"), false),
    DESENVOLVEDOR_JUNIOR(new BigDecimal("3000.00"), false),
    EXECUTIVO_DE_VENDAS(new BigDecimal("3500.00"), true),
    DESENVOLVEDOR_PLENO(new BigDecimal("6000.00"), false),
    DESENVOLVEDOR_SENIOR(new BigDecimal("9500.00"), false),
    GERENTE_DE_PROJETOS(new BigDecimal("11000.00"), false),
    DIRETOR_DE_TECNOLOGIA(new BigDecimal("18000.00"), false);

    private final BigDecimal salarioBase;
    private final boolean recebeComissao;

    Cargo(BigDecimal salarioBase, boolean recebeComissao) {
        this.salarioBase = salarioBase;
        this.recebeComissao = recebeComissao;
    }

    public BigDecimal getSalarioBase() {
        return salarioBase;
    }

    public boolean isRecebeComissao() {
        return recebeComissao;
    }
}
