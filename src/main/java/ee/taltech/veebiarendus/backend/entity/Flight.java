package ee.taltech.veebiarendus.backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@Entity
public class Flight {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Date departuredate;
    private String company;

    @ManyToOne
    @JoinColumn(name = "departure")
    private Airport departureAirport;

    @ManyToOne
    @JoinColumn(name = "destination")
    private Airport destinationAirport;
}
