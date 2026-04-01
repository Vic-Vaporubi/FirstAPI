package com.firstApi.fapi.service;

import com.firstApi.fapi.database.model.ProdutosEntity;
import com.firstApi.fapi.dto.ProdutoDto;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@org.springframework.stereotype.Service
public class Service {

    private static final List<ProdutosEntity> PRODUTOS = new ArrayList<>();

    static {
        PRODUTOS.add(ProdutosEntity.builder()
                .id(1)
                .nome("Notebook")
                .quantidade(2)
                .preco(new BigDecimal(1500))
                .build());
        PRODUTOS.add(ProdutosEntity.builder()
                .id(2)
                .nome("Teclado")
                .quantidade(3)
                .preco(new BigDecimal(500))
                .build());
    }

    public static List<ProdutosEntity> findProdutos(){
        return new ArrayList<>(PRODUTOS);
    }

    public static ProdutosEntity createProduto(ProdutoDto produtoDto) {
        Integer identificador = PRODUTOS.stream()
                .mapToInt(ProdutosEntity::getId)
                .max()
                .orElse(0) + 1;

        ProdutosEntity novoProduto = ProdutosEntity.builder()
                .id(identificador)
                .nome(produtoDto.getNome())
                .quantidade(produtoDto.getQuantidade())
                .preco(produtoDto.getPreco())
                .build();

        PRODUTOS.add(novoProduto);
        return novoProduto;
    }

    public static ProdutosEntity updateProduto(ProdutoDto produtoDto, Integer id) {
        ProdutosEntity produto = PRODUTOS.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

        produto.setNome(produtoDto.getNome());
        produto.setQuantidade(produtoDto.getQuantidade());
        produto.setPreco(produtoDto.getPreco());
        return produto;

    }

    public static void deleteProduto(Integer id) {
        PRODUTOS.removeIf(p -> p.getId().equals(id));

    }
}
