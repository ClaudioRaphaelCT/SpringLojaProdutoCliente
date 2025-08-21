package com.raphael.financeiro.domain.produto;

import com.raphael.financeiro.dto.produto.ProdutoRequest;
import com.raphael.financeiro.dto.produto.ProdutoResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Mappings;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProdutoMapper {

    @Mappings({
            @Mapping(source = "nome", target = "nome"),
            @Mapping(source = "quantidade", target = "quantidade"),
            @Mapping(source = "valor", target = "valor"),
            @Mapping(target = "id", ignore = true),
            @Mapping(target = "loja", ignore = true)
    })
    Produto toEntity(ProdutoRequest produtoRequest);

    ProdutoResponse toDTO(Produto produto);

    List<ProdutoResponse> toDTOList(List<Produto> produtos);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "loja", ignore = true)
    Produto updateFromRequest(ProdutoRequest request, @MappingTarget Produto produto);
}
