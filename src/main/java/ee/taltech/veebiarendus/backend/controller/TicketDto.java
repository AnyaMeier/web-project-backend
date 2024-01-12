package ee.taltech.veebiarendus.backend.controller;

import lombok.Data;

@Data
public class TicketDto {

    private Long id;
    private Long flight;
    private String seatNumber;
    private float price;
    private boolean booked;
}
