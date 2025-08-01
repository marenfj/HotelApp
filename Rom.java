package Prosjekt;


import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import javafx.util.Pair;

public class Rom implements Filbehandling {
    
    private int romnr;
    private double pris;
    List<Pair<LocalDate, LocalDate>> opptatteDatoer = new ArrayList<>();
    private String filnavn;


    public Rom() {   
    }

    public int getRomnr() {
        return romnr;
    }

    public void setRomnr(int romnr) {
        this.romnr = romnr;
    }

    public double getPris() {
        return pris;
    }

    public void setPris(double pris) {
        this.pris = pris;
    }

    public List<Pair<LocalDate, LocalDate>> getListe() {
        return this.opptatteDatoer;
    }

    public void addDato(LocalDate fra, LocalDate til) {
        this.opptatteDatoer.add(new Pair<LocalDate,LocalDate>(fra,til));
    }

    //beregner antall dager kunden skal ha rommet
    public long antallDager(LocalDate fra, LocalDate til) {
        return ChronoUnit.DAYS.between(fra,til);
    }

    //Beregner prisen til hotellrommet basert på antall dager kunden skal ha rommet
    public double beregnPris(LocalDate fra, LocalDate til) { 
        long antallDager = this.antallDager(fra, til);
        double totalt = antallDager * this.pris;
        return totalt;
    }

    //Legger til datoene i en bestilling til rommets opptatt-liste
    public void addRomBestilling(LocalDate fra, LocalDate til) {
        this.opptatteDatoer.add(new Pair<LocalDate,LocalDate>(fra, til));
    }

    //metode som skriver fradatoene og tildatoene til en fil, hvor hvert datopar er separert med ";""
    @Override
    public boolean skrivTilFil() { 
        try {
            this.filnavn = "Booking" + this.romnr + ".txt";
            File file = new File(filnavn);
            if (!file.exists()) {
                file.createNewFile();
            }
            FileWriter fw = new FileWriter(file, true);
            BufferedWriter bw = new BufferedWriter(fw);
            for (Pair<LocalDate, LocalDate> pair : opptatteDatoer) {
                LocalDate fraDato = pair.getKey();
                LocalDate tilDato = pair.getValue();
                bw.write(fraDato.toString() + ";" + tilDato.toString() + "\n");
            }
            bw.close();
            return true;

        } catch (IOException e) {
            System.out.println("Klarer ikke å skrive til filen");
            return false;
        }
    }

    public String filNavn() {
        return this.filnavn;
    }
    
    //metode som leser fra fila med datoparene som er opptatt
    public void lesFraFil() {
        try {
            System.out.println("leser fra fil");
            String filnavn = "Booking" + this.romnr + ".txt";
            BufferedReader reader = new BufferedReader(new FileReader(filnavn));
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isEmpty()) {
                    continue;
                }
                String[] dates = line.split(";");
                LocalDate fraDato = LocalDate.parse(dates[0]);
                LocalDate tilDato = LocalDate.parse(dates[1]);
                this.opptatteDatoer.add(new Pair<LocalDate,LocalDate>(fraDato, tilDato));
            }
            reader.close();

        } catch (IOException e) {
            System.out.println("Klarer ikke lese filen" + e.getMessage());
        }
    }
}
