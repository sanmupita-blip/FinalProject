package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Class of the address
 * @author Angel Santiago Pita Munevar (2629291)
 */
@Setter
@Getter
@EqualsAndHashCode
@ToString
public class Address {
    private int streetNo;
    private String street;
    private String city;
    private String postalCode;
    private Province province;

    public enum Province {
        AB, BC, MB, NB, NL, NS, ON, PE, QC, SK
    }
}
