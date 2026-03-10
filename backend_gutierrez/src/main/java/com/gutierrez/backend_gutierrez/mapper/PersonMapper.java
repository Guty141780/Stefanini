package com.gutierrez.backend_gutierrez.mapper;

import com.gutierrez.backend_gutierrez.dto.PersonDto;
import com.gutierrez.backend_gutierrez.model.Person;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PersonMapper {

    PersonDto toDto(Person person);

    Person toEntity(PersonDto personDto);

    List<PersonDto> toDtoList(List<Person> persons);

    void updateEntityFromDto(PersonDto dto, @MappingTarget Person entity);
}
