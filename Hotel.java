package Prosjekt;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javafx.util.Pair;

public class Hotel {
    
    private List<Rom> romOversikt = new ArrayList<>();
    

    //kontruktør som legger til rommene hotellet har i en liste "romOversikt"
    public Hotel() {

        romOversikt.add(new Enkeltrom(1));
        romOversikt.add(new Enkeltrom(2));
        romOversikt.add(new Enkeltrom(3));
        romOversikt.add(new Enkeltrom(4));
        romOversikt.add(new Enkeltrom(5));
        romOversikt.add(new Dobbeltrom(6));
        romOversikt.add(new Dobbeltrom(7));
        romOversikt.add(new Dobbeltrom(8));
        romOversikt.add(new Dobbeltrom(9));
        romOversikt.add(new Dobbeltrom(10));
    }

    public List<Rom> getRomListe() {
        return new ArrayList<>(this.romOversikt);
    }

    //Bestiller enkeltrom, og legger de aktuelle datoene til den lista som tilhører rommet
    /* public boolean bestillEnkeltrom(Rom rom, LocalDate fra, LocalDate til) {
        for(Pair<LocalDate, LocalDate> dato : rom.getListe()){
            LocalDate startDato = dato.getKey();
            LocalDate sluttDato = dato.getValue();

            if (startDato.isAfter(fra) && startDato.isBefore(til)) {
                throw new IllegalArgumentException("Disse datoene er ikke tilgjengelig");
            }
            
            if (sluttDato.isAfter(fra) && sluttDato.isBefore(til)) {
                throw new IllegalArgumentException("Disse datoene er ikke tilgjengelig");
            }

            if (startDato.isBefore(fra) && sluttDato.isAfter(til)) {
                throw new IllegalArgumentException("Disse datoene er ikke tilgjengelig");
            }
        }
        rom.getListe().add(new Pair<LocalDate, LocalDate>(fra, til));
        return true;
    } */

    //validerer at datoene er i riktig rekkefølge
    public boolean gyldigPeriode(LocalDate fra, LocalDate til) {
        if (til.isBefore(fra) || fra.isEqual(til)) {
            return false;
        }
        return true;
    }

    //returner true dersom rommet er ledig de aktuelle datoene
    public boolean sjekkOmRomLedig(LocalDate fra, LocalDate til, Rom rom) {
        rom.lesFraFil();
        for(Pair<LocalDate, LocalDate> dato : rom.getListe()){
            LocalDate startDato = dato.getKey();
            LocalDate sluttDato = dato.getValue();

            System.out.println(startDato + " og " + sluttDato);

            if (startDato.isEqual(fra) || sluttDato.isEqual(til)) {
                return false;
            }

            if (startDato.isAfter(fra) && startDato.isBefore(til)) {
                return false;   
            }

            if (sluttDato.isAfter(fra) && sluttDato.isBefore(til)) {
                return false;
            }

            if (startDato.isBefore(fra) && sluttDato.isAfter(til)) {
                return false;
            }
        }
        return true;
    }
}
