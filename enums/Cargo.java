package com.bruno.projetos.folha_pagamento.enums;


import java.math.BigDecimal;

public enum Cargo {

    ESTAGIARIO(new BigDecimal("1621.00"),false),
    DESENVOLVEDOR_JUNIOR(new BigDecimal("3000.00"),false),
    EXECUTIVO_DE_VENDAS(new BigDecimal("3500.00"),true),
    DESENVOLVEDOR_SENIOR(new BigDecimal("9500.00"),false),
    GERENTE_DE_PROJETOS(new BigDecimal("11000.00"),false);

    private final BigDecimal salarioBase;
    private final boolean recebeComissao;

    Cargo(BigDecimal salarioBase, boolean recebeComissao){
        this.recebeComissao = recebeComissao;
        this.salarioBase = salarioBase;
    }
}
