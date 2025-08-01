package exampleproject.ProsjektTest;


import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import Prosjekt.Bestilling;


public class BestillingsTest {

    @Test
    @DisplayName("Sjekker om input-navn er gyldig")
    public void testValidateNavn() {
        Bestilling bestilling = new Bestilling();
        String navn1 = "";
        String navn2 = "Maren Fagerhaug Johansen";

        Boolean test = bestilling.validateNavn(navn1);
        assertFalse(test);
        Boolean test2 = bestilling.validateNavn(navn2);
        assertTrue(test2);
    }

    @Test
    @DisplayName("Sjekker om ipnut-telefonnr er gylig")
    public void testValidateTelefon() {
        Bestilling bestilling = new Bestilling();
        String telefonnr1 = "9587652";
        String telefonnr2 = "94886384";

        Boolean test = bestilling.validateTelefonnr(telefonnr1);
        assertFalse(test);
        Boolean test2 = bestilling.validateTelefonnr(telefonnr2);
        assertTrue(test2);
    }
    
}
