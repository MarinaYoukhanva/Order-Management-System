package org.example.core.dto;

import org.example.persistence.entity.Address;

public record CustomerSaveReqDto(

        String firstname,
        String lastname,
        String username,
        String password,
        String email,
        String phoneNumber,
        Address address
) {
}
