package be.kdg.programming5.movieinfoproject.controllers.api.dtos;


import be.kdg.programming5.movieinfoproject.domain.Director;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface DirectorInfoMapper {
    DirectorDto toDirectorInfoMapper(Director director);
}
