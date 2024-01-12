package ee.taltech.veebiarendus.backend.controller;

import lombok.Data;

@Data
public class BookingDto {
    private Long id;
    private Long ticketID;
    private String username;
}
