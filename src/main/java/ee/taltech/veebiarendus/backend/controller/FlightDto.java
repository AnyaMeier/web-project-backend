package ee.taltech.veebiarendus.backend.controller;

import lombok.Data;

import java.util.Date;

@Data
public class FlightDto {

    private Integer id;
    private Long departure;
    private Long destination;
    private Date departuredate;
}
