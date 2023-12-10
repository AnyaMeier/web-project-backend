package ee.taltech.veebiarendus.backend.controller;

import lombok.Data;

@Data
public class CreateUserRequest {

    private Integer id;
    private String username;
    private String password;
}
