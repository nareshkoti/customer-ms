package com.naresh.customer.mapping;

import com.naresh.customer.dto.CustomerDTO;
import com.naresh.customer.model.CustomerDetails;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "lastModifiedBy", ignore = true)
    @Mapping(target = "lastModifiedAt", ignore = true)
    CustomerDetails convert(final CustomerDTO customerDTO);


    CustomerDTO convert(final CustomerDetails customerDetails);

    @AfterMapping
    default void convert(final CustomerDTO customerDTO, @MappingTarget final CustomerDetails customerDetails) {
        customerDetails.setCreatedBy("USER");
        customerDetails.setLastModifiedBy("USER");
    }
}
