package com.raphael.financeiro.domain.cliente;

import com.raphael.financeiro.dto.cliente.ClienteRequest;
import com.raphael.financeiro.dto.cliente.ClienteResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ClienteMapper {

    @Mapping(target = "id", ignore = true)
    Cliente toEntity(ClienteRequest request);

    ClienteResponse toDTO(Cliente cliente);

    List<ClienteResponse> toDTOList(List<Cliente> clientes);

    @Mapping(target = "id", ignore = true)
    Cliente updateFromRequest(ClienteRequest request, @MappingTarget Cliente cliente);
}
