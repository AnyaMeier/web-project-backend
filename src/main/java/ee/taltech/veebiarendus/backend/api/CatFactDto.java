package ee.taltech.veebiarendus.backend.api;

import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class CatFactDto {
    String fact;
    int length;
}
