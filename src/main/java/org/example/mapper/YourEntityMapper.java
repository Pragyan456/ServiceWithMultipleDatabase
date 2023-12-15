package org.example.mapper;

import org.example.model.YourEntity;
import org.example.model.YourEntityRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface YourEntityMapper {
    @Mapping(target = "description", source = "desc")
    @Mapping(target = "quantity", source = "qty")
    @Mapping(target = "price", source = "cost")
    YourEntity toEntity(YourEntityRequest request);

    @Mapping(target = "desc", source = "description")
    @Mapping(target = "qty", source = "quantity")
    @Mapping(target = "cost", source = "price")
    YourEntityRequest toRequest(YourEntity entity);
}