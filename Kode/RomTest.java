package exampleproject.ProsjektTest;


import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import Prosjekt.Dobbeltrom;
import Prosjekt.Enkeltrom;


public class RomTest {

    @Test
    @DisplayName("Sjekker at prisen beregnes rett på både enkeltrom og dobbeltrom")
    public void testBeregnPris() {
        Enkeltrom enkeltrom = new Enkeltrom(3);
        Dobbeltrom dobbeltrom = new Dobbeltrom(7);

        LocalDate fraDato = LocalDate.now();
        LocalDate tilDato = fraDato.plusDays(2);

        assertEquals(1000.0, enkeltrom.beregnPris(fraDato, tilDato));
        assertEquals(2000.0, dobbeltrom.beregnPris(fraDato, tilDato));
    }

    @Test
    @DisplayName("Sjekker at man får skrivet til fil, og at det blir skrevet til riktig filnavn")
    public void testSkrivTilFil() {
        Enkeltrom enkeltrom = new Enkeltrom(1);
        Dobbeltrom dobbeltrom = new Dobbeltrom(6);

        Boolean test1 = enkeltrom.skrivTilFil();
        assertTrue(test1);
        assertEquals("Booking1.txt", enkeltrom.filNavn());

        Boolean test2 = dobbeltrom.skrivTilFil();
        assertTrue(test2);
        assertEquals("Booking6.txt", dobbeltrom.filNavn());
    }   
}
