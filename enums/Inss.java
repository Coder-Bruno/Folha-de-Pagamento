package com.bruno.projetos.folha_pagamento.enums;

import java.math.BigDecimal;

public enum Inss {

    FAIXA_1(new BigDecimal("1518.00"), new BigDecimal("0.075")),
    FAIXA_2(new BigDecimal("2793.88"), new BigDecimal("0.09")),
    FAIXA_3(new BigDecimal("4190.83"), new BigDecimal("0.12")),
    FAIXA_4(new BigDecimal("8157.41"), new BigDecimal("0.14"));

    private BigDecimal limiteMaximo;
    private BigDecimal aliquota;

    Inss(BigDecimal limiteMaximo, BigDecimal aliquota) {
        this.aliquota = aliquota;
        this.limiteMaximo = limiteMaximo;
    }

    public BigDecimal calcularSalarioComDescontos(BigDecimal salarioBruto){

        BigDecimal salarioDesconto;
        BigDecimal faixaDesconto;

        for(Inss faixa : Inss.values()){

            if(salarioBruto.compareTo(faixa.limiteMaximo) <= 0){
                faixaDesconto = salarioBruto.multiply(faixa.aliquota);
            }

        }
    }
}

