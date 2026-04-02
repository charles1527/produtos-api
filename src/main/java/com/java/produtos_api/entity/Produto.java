package com.java.produtos_api.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
//import lombok.Getter;
//import lombok.Setter;
//import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity(name = "Produto")
@Table(name = "produtos")
//@Getter
//@Setter
//@NoArgsConstructor
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Obrigatório preencher o nome do produto")
    private String nome;

    @NotNull(message = "Obrigatório preencher o preço")
    @DecimalMin(value = "0.01", message = "O preço deve ser maior que zero")
    private BigDecimal preco;

    private String descricao;

    public Produto(){
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public @NotBlank(message = "Obrigatório preencher o nome do produto") String getNome() {
        return nome;
    }

    public void setNome(@NotBlank(message = "Obrigatório preencher o nome do produto") String nome) {
        this.nome = nome;
    }

    public @NotNull(message = "Obrigatório preencher o preço") @DecimalMin(value = "0.01", message = "O preço deve ser maior que zero") BigDecimal getPreco() {
        return preco;
    }

    public void setPreco(@NotNull(message = "Obrigatório preencher o preço") @DecimalMin(value = "0.01", message = "O preço deve ser maior que zero") BigDecimal preco) {
        this.preco = preco;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
