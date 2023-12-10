package ee.taltech.veebiarendus.backend.controller;

import lombok.Data;

@Data
public class UserDto {

    private Long id;
    private String username;
    private String password;
}
