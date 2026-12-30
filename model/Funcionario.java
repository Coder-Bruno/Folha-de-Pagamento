package com.bruno.projetos.folha_pagamento.model;

import com.bruno.projetos.folha_pagamento.enums.Cargo;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class Funcionario {

    private BigDecimal salario;
    private final UUID uid;
    private String nome;
    private String cpf;
    private final LocalDateTime dataDeAdmissao;
    private Cargo cargo;

    public Funcionario(String nome, String cpf, Cargo cargo) {
        this.uid = UUID.randomUUID();
        this.nome = nome;
        this.cpf = cpf;
        this.dataDeAdmissao = LocalDateTime.now();
        this.cargo = cargo;
    }


    public BigDecimal getSalario() {
        return salario;
    }

    public void setSalario(BigDecimal salario) {
        this.salario = salario;
    }

    public UUID getUid() {
        return uid;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public LocalDateTime getDataDeAdmissao() {
        return dataDeAdmissao;
    }

    public Cargo getCargo() {
        return cargo;
    }

    public void setCargo(Cargo cargo) {
        this.cargo = cargo;
    }

    public BigDecimal calcularSalarioBruto() {
        return BigDecimal.ZERO;
    }

    ;

    public BigDecimal calcularDescontos() {
        return BigDecimal.ZERO;
    }

    ;

    public BigDecimal calcularSalarioLiquido() {
        return calcularSalarioBruto().subtract(calcularDescontos());
    }

    ;
}
