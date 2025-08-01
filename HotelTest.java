package exampleproject.ProsjektTest;

import static org.junit.jupiter.api.Assertions.assertFalse;
import java.time.LocalDate;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import Prosjekt.Enkeltrom;
import Prosjekt.Hotel;

public class HotelTest {
    
    @Test
    @DisplayName("Sjekker at det ikke går an å ha en ugyldig tidsperiode")
    public void testGyldigPeriode() {
        LocalDate fraDato = LocalDate.now();
        LocalDate tilDato = fraDato.minusDays(2);

        Hotel hotel = new Hotel();
        
        assertFalse(hotel.gyldigPeriode(fraDato, tilDato));
    }

    @Test
    @DisplayName("Sjekker at rommet får status opptatt når du prøver å bestille samme rom i samme tidsperiode")
    public void testSjekkOmRomLedig() {
        Hotel hotel = new Hotel();
        Enkeltrom enkeltrom = new Enkeltrom(4);
        LocalDate fraDato = LocalDate.now();
        LocalDate tilDato = fraDato.plusDays(3);
        enkeltrom.addRomBestilling(fraDato, tilDato);

        LocalDate fra = LocalDate.now();
        LocalDate til = fra.plusDays(2);
        Boolean test = hotel.sjekkOmRomLedig(fra, til, enkeltrom);

        assertFalse(test);
    }
}
