package com.HelpDesk.MicroserviceUser.mappers;


import com.HelpDesk.MicroserviceUser.DTO.UpdateMotDePasseDto;
import com.HelpDesk.MicroserviceUser.DTO.UpdateProfileDto;
import com.HelpDesk.MicroserviceUser.DTO.UserDto;
import com.HelpDesk.MicroserviceUser.DTO.ticketDto;
import com.HelpDesk.MicroserviceUser.Model.User;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.factory.Mappers;

import javax.security.auth.kerberos.KerberosTicket;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface UpdateUserProfileMapper {

    UpdateUserProfileMapper INSTANCE= Mappers.getMapper(UpdateUserProfileMapper.class);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateUserFromDto(UpdateProfileDto dto, @MappingTarget User user);


}

