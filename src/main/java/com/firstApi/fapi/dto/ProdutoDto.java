package com.firstApi.fapi.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class ProdutoDto {

    private String nome;
    private Integer quantidade;
    private BigDecimal preco;
}
