package com.firstApi.fapi.database.model;

import jdk.jshell.Snippet;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProdutosEntity {

    private Integer id;
    private String nome;
    private Integer quantidade;
    private BigDecimal preco;

}
