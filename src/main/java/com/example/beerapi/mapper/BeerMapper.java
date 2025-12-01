package com.example.beerapi.mapper;
import com.example.beerapi.dto.*; import com.example.beerapi.entity.*;
import org.mapstruct.*; import org.mapstruct.factory.Mappers;
@Mapper(componentModel="spring")
public interface BeerMapper{
 BeerMapper INSTANCE = Mappers.getMapper(BeerMapper.class);
 Beer toModel(BeerDTO dto); BeerDTO toDTO(Beer beer);
}