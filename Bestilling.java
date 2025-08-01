package Prosjekt;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;


public class Bestilling implements Filbehandling{
    
    private int bestillingsnr = 0;
    private String navn;
    private String telefonnummer;
    private LocalDate fraDato, tilDato;
    private int romnr;

    private ArrayList<String> bestillingsListe = new ArrayList<>();

    
    public Bestilling() {   
    }

    public int getBestillingsnr() {
        this.bestillingsnr = this.bestillingsListe.size();
        return bestillingsnr;
    }

    public void setBestillingsnr(int bestillingsnr) {
        this.bestillingsnr = bestillingsnr;
    }

    public String getNavn() {
        return navn;
    }

    public void setNavn(String navn) {
        this.navn = navn;
    }

    public String getTelefonnummer() {
        return telefonnummer;
    }

    public void setTelefonnummer(String telefonnummer) {
        this.telefonnummer = telefonnummer;
    }

    public LocalDate getFraDato() {
        return fraDato;
    }

    public void setFraDato(LocalDate fraDato) {
        this.fraDato = fraDato;
    }

    public LocalDate getTilDato() {
        return tilDato;
    }

    public void setTilDato(LocalDate tilDato) {
        this.tilDato = tilDato;
    }

    public int getRomnr() {
        return romnr;
    }

    public void setRomnr(int romnr) {
        this.romnr = romnr;
    }

    public void addBestilling() {
        String line = this.romnr + "#" + this.navn + "#" + this.telefonnummer + "#" + this.fraDato.toString() + "#" + this.tilDato.toString();
        this.bestillingsListe.add(line);
    }

    @Override
    public boolean skrivTilFil() {
        try {
            File file = new File("Bestillinger.txt");
            if (!file.exists()) {
                file.createNewFile();
            }
            FileWriter fw = new FileWriter(file, false);
            BufferedWriter bw = new BufferedWriter(fw);
            for (int i = 0 ; i < this.bestillingsListe.size() ; i++){
                String line = (i+1) + ";" + this.bestillingsListe.get(i);
                bw.write(line);
                bw.newLine();
            }
            bw.close();
            return true;
        } 
        catch (IOException e) {
            return false;
        }
    }

    @Override
    public void lesFraFil() {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("Bestillinger.txt"));
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim() != "" ) {
                    String[] liste1 = line.split(";");  //String[] er en array av string
                    String s = liste1[1].toString();
                    //System.out.println(s); 
                    
                    this.bestillingsListe.add(s);
                }
            }
            reader.close();
        }
        catch (IOException e) {
        }
    }

    public boolean validateNavn(String navn) {
        boolean isValidString = true;
        if (navn == "") {
            return false;
        }
        for (int i = 0; i < navn.length(); i++) {
            char c = navn.charAt(i);
            if (Character.isDigit(c)) {
                isValidString = false;
                break;
            }
        }
        return isValidString;
    }

    public boolean validateTelefonnr(String telefonnummer) {
        
        if (telefonnummer.length() != 8) { 
            return false;
        }
        try { 
            double d = Double.parseDouble(telefonnummer); 
            return true;
        } 
        catch (NumberFormatException nfe) {
            return false; 
        }     
    }
}



 