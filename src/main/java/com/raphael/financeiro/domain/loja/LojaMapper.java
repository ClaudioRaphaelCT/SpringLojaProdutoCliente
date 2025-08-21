package com.raphael.financeiro.domain.loja;

import com.raphael.financeiro.domain.produto.ProdutoMapper;
import com.raphael.financeiro.dto.loja.LojaRequest;
import com.raphael.financeiro.dto.loja.LojaResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring", uses = {ProdutoMapper.class})
public interface LojaMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "produtos", ignore = true)
    Loja toEntity(LojaRequest request);

    LojaResponse toDTO(Loja loja);

    List<LojaResponse> toDTOList(List<Loja> lojas);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "produtos", ignore = true)
    @Mapping(target = "lucro", ignore = true)
    Loja updateFromRequest(LojaRequest request, @MappingTarget Loja loja);
}
