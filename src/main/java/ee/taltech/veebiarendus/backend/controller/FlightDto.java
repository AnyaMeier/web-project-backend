package ee.taltech.veebiarendus.backend.controller;

import lombok.Data;

import java.util.Date;

@Data
public class FlightDto {

    private Integer id;
    private String departure;
    private String destination;
    private String company;
    private Date departuredate;
}
