package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Class of the address
 * @author Angel Santiago Pita Munevar (2629291)
 */
@Getter
@EqualsAndHashCode
@ToString
public class Address {
    @Setter
    private int streetNo;
    @Setter
    private String street;
    @Setter
    private String city;
    @Setter
    private Province province;
    private String postalCode;

    public enum Province {
        AB, BC, MB, NB, NL, NS, ON, PE, QC, SK
    }

    public Address(int streetNo, String street, String city, Province province, String postalCode) {
        if (isPostalCodeValid(postalCode)) {
            this.streetNo = streetNo;
            this.street = street;
            this.city = city;
            this.province = province;
            this.postalCode = postalCode.toUpperCase();
        } else {
            this.streetNo = 0;
            this.street = null;
            this.city = null;
            this.province = null;
            this.postalCode = null;
        }
    }

    /**
     * Checks if a postal code is valid or not
     *
     * @param postalCode the postal code to be checked
     * @return true if the postal code is valid, else false
     */
    public static boolean isPostalCodeValid(String postalCode) {
        if (postalCode == null || postalCode.length() != 6) {
            return false;
        }

        for (int i = 0; i < postalCode.length(); i++) {
            char c = postalCode.charAt(i);
            boolean isCharValid = (i % 2 == 0) ? Character.isLetter(c) : Character.isDigit(c);

            if (!isCharValid) {
                return false;
            }
        }

        return true;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = (isPostalCodeValid(postalCode)) ? postalCode.toUpperCase() : this.postalCode;
    }
}
