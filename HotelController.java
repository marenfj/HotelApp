package Prosjekt;


import java.time.LocalDate;
import java.util.List;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;


public class HotelController {
    
    @FXML
    private DatePicker fraDatoDatePicker, tilDatoDatePicker;
    @FXML
    private Button searchButton, enkeltrom1Button, enkeltrom2Button, enkeltrom3Button, enkeltrom4Button, enkeltrom5Button, dobbeltrom1Button, dobbeltrom2Button, dobbeltrom3Button, dobbeltrom4Button, dobbeltrom5Button;
    @FXML
    private TextField telefonTextField, fulltNavnTextField; 
    @FXML
    private Pane bakgrunn;
    @FXML
    private Label overskriftsLabel, tilDatoLabel, fraDatoLabel, datoLabel, valgLabel, romLabel, prisLabel, dataLabel, fulltNavnLabel, telefonLabel, bestillingsLabel, tilbakemelding, telefonValideringsLabel, navnValideringLabel;
    @FXML
    private Button bestillButton;

    private Hotel hotel = new Hotel();
    private int valgtRom;
    private Bestilling bestilling = new Bestilling();
    private Rom rom = new Rom();


    //metode som bruker andre klasser sine metoder til å validere datoer, og å sjekke om rommene er ledige eller ikke den aktuelle tidsperioden
    @FXML
    private void handleSearchButton() {
        LocalDate fraDato = fraDatoDatePicker.getValue();
        LocalDate tilDato = tilDatoDatePicker.getValue();

        if (!this.hotel.gyldigPeriode(fraDato, tilDato)) {
            tilbakemelding.setText("Ugyldig periode.");
            tilbakemelding.setVisible(true);
        }

        else {

            tilbakemelding.setVisible(false);
            List<Rom> romListe = hotel.getRomListe();

            if (hotel.sjekkOmRomLedig(fraDato, tilDato, romListe.get(0)) == true) {
                enkeltrom1Button.setStyle("-fx-background-color: #80DE7E");//rommene som er ledig forblir grønne
                enkeltrom1Button.setDisable(false);
                
            }
            else  {
                enkeltrom1Button.setStyle("-fx-background-color: #878A87");
                enkeltrom1Button.setDisable(true);
            } 

            if (hotel.sjekkOmRomLedig(fraDato, tilDato, romListe.get(1)) == true) {
                enkeltrom2Button.setStyle("-fx-background-color: #80DE7E");
                enkeltrom2Button.setDisable(false);
            }
            else {
                enkeltrom2Button.setStyle("-fx-background-color: #878A87");
                enkeltrom2Button.setDisable(true);
            } 

            if (hotel.sjekkOmRomLedig(fraDato, tilDato, romListe.get(2)) == true) {
                enkeltrom3Button.setStyle("-fx-background-color: #80DE7E");
                enkeltrom3Button.setDisable(false);
                
            }
            else {
                enkeltrom3Button.setStyle("-fx-background-color: #878A87");
                enkeltrom3Button.setDisable(true);
            } 

            if (hotel.sjekkOmRomLedig(fraDato, tilDato, romListe.get(3)) == true) {
                enkeltrom4Button.setStyle("-fx-background-color: #80DE7E");
                enkeltrom4Button.setDisable(false);
            }
            else {
                enkeltrom4Button.setStyle("-fx-background-color: #878A87");
                enkeltrom4Button.setDisable(true);
            } 

            if (hotel.sjekkOmRomLedig(fraDato, tilDato, romListe.get(4)) == true) {
                enkeltrom5Button.setStyle("-fx-background-color: #80DE7E");
                enkeltrom5Button.setDisable(false);
            }
            else {
                enkeltrom5Button.setStyle("-fx-background-color: #878A87");
                enkeltrom5Button.setDisable(true);
            } 

            if (hotel.sjekkOmRomLedig(fraDato, tilDato, romListe.get(5)) == true) {
                dobbeltrom1Button.setStyle("-fx-background-color: #80DE7E");
                dobbeltrom1Button.setDisable(false);
            }
            else {
                dobbeltrom1Button.setStyle("-fx-background-color: #878A87");
                dobbeltrom1Button.setDisable(true);
            }

            if (hotel.sjekkOmRomLedig(fraDato, tilDato, romListe.get(6)) == true) {
                dobbeltrom2Button.setStyle("-fx-background-color: #80DE7E");
                dobbeltrom2Button.setDisable(false);
            }
            else {
                dobbeltrom2Button.setStyle("-fx-background-color: #878A87");
                dobbeltrom2Button.setDisable(true);
            }

            if (hotel.sjekkOmRomLedig(fraDato, tilDato, romListe.get(7)) == true) {
                dobbeltrom3Button.setStyle("-fx-background-color: #80DE7E");
                dobbeltrom3Button.setDisable(false);
            }
            else {
                dobbeltrom3Button.setStyle("-fx-background-color: #878A87");
                dobbeltrom3Button.setDisable(true);
            }

            if (hotel.sjekkOmRomLedig(fraDato, tilDato, romListe.get(8)) == true) {
                dobbeltrom4Button.setStyle("-fx-background-color: #80DE7E");
                dobbeltrom4Button.setDisable(false);
            }
            else {
                dobbeltrom4Button.setStyle("-fx-background-color: #878A87");
                dobbeltrom4Button.setDisable(true);
            }

            if (hotel.sjekkOmRomLedig(fraDato, tilDato, romListe.get(9)) == true) {
                dobbeltrom5Button.setStyle("-fx-background-color: #80DE7E");
                dobbeltrom5Button.setDisable(false);
            }
            else {
                dobbeltrom5Button.setStyle("-fx-background-color: #878A87");
                dobbeltrom5Button.setDisable(true);
            }

            enkeltrom1Button.setOnAction(new EventHandler<ActionEvent>() {
                @Override
                public void handle(ActionEvent event) {
                    bestillEnkeltRom(0, event);
                }   
            });

            enkeltrom2Button.setOnAction(new EventHandler<ActionEvent>() {
                @Override
                public void handle(ActionEvent event) {
                    bestillEnkeltRom(1, event);
                }   
            });

            enkeltrom3Button.setOnAction(new EventHandler<ActionEvent>() {
                @Override
                public void handle(ActionEvent event) {
                    bestillEnkeltRom(2, event);
                }   
            });

            enkeltrom4Button.setOnAction(new EventHandler<ActionEvent>() {
                @Override
                public void handle(ActionEvent event) {
                    bestillEnkeltRom(3, event);
                }   
            });

            enkeltrom5Button.setOnAction(new EventHandler<ActionEvent>() {
                @Override
                public void handle(ActionEvent event) {
                    bestillEnkeltRom(4, event);
                }   
            });

            dobbeltrom1Button.setOnAction(new EventHandler<ActionEvent>() {
                @Override
                public void handle(ActionEvent event) {
                    bestillDobbeltRom(5, event);
                }   
            });

            dobbeltrom2Button.setOnAction(new EventHandler<ActionEvent>() {
                @Override
                public void handle(ActionEvent event) {
                    bestillDobbeltRom(6, event);
                }   
            });

            dobbeltrom3Button.setOnAction(new EventHandler<ActionEvent>() {
                @Override
                public void handle(ActionEvent event) {
                    bestillDobbeltRom(7, event);
                }   
            });

            dobbeltrom4Button.setOnAction(new EventHandler<ActionEvent>() {
                @Override
                public void handle(ActionEvent event) {
                    bestillDobbeltRom(8, event);
                }   
            });

         dobbeltrom5Button.setOnAction(new EventHandler<ActionEvent>() {
                @Override
                public void handle(ActionEvent event) {
                    bestillDobbeltRom(9, event);
                }   
            });
        }
    }

    //metode som aktiverer knappen til enkeltrom og spesifiserer hvilket rom som ble valgt. Metoden bytter også om til en oversikt over hvilken bestilling du ønsker.
    @FXML
    private void bestillEnkeltRom(int n, ActionEvent event) {
        System.out.println("Enkeltrom index" + n);
        Enkeltrom rom = new Enkeltrom(n);
        
        LocalDate fraDato = fraDatoDatePicker.getValue();
        LocalDate tilDato = tilDatoDatePicker.getValue();
        Enkeltrom appRom = rom;

        appRom = (Enkeltrom) hotel.getRomListe().get(n);//finner enkeltrom n i lista med rom
        appRom.addDato(fraDato, tilDato); //legger til datoene i rommets opptatt-liste

        overskriftsLabel.setVisible(false);
        fraDatoLabel.setVisible(false);
        tilDatoLabel.setVisible(false);
        searchButton.setVisible(false);
        fraDatoDatePicker.setVisible(false);
        tilDatoDatePicker.setVisible(false);
        enkeltrom1Button.setVisible(false);
        enkeltrom2Button.setVisible(false);
        enkeltrom3Button.setVisible(false);
        enkeltrom4Button.setVisible(false);
        enkeltrom5Button.setVisible(false);
        dobbeltrom1Button.setVisible(false);
        dobbeltrom2Button.setVisible(false);
        dobbeltrom3Button.setVisible(false);
        dobbeltrom4Button.setVisible(false);
        dobbeltrom5Button.setVisible(false);
        this.valgtRom = n+1;
        valgLabel.setVisible(true);
        valgLabel.setText("Du har valgt rom nr " + valgtRom);
        romLabel.setVisible(true);
        romLabel.setText("Enkeltrom");
        prisLabel.setVisible(true);
        prisLabel.setText("Pris: " + (int) rom.beregnPris(fraDato, tilDato) + ",-");
        datoLabel.setVisible(true);
        datoLabel.setText("Fra: " + fraDato + " Til: " + tilDato);
        telefonLabel.setVisible(true);
        fulltNavnLabel.setVisible(true);
        telefonTextField.setVisible(true);
        fulltNavnTextField.setVisible(true);
        bestillButton.setVisible(true);   
        this.bestilling.setFraDato(fraDato);
        this.bestilling.setTilDato(tilDato);
        this.bestilling.setRomnr(valgtRom);
    }

     //metode som aktiverer knappen til dobbeltrom og spesifiserer hvilket rom som ble valgt. Metoden bytter også om til en oversikt over hvilken bestilling du ønsker.
    @FXML
    private void bestillDobbeltRom(int n, ActionEvent event) {
        System.out.println("Dobbeltrom index " + n);
        Dobbeltrom rom = new Dobbeltrom(n);

        LocalDate fraDato = fraDatoDatePicker.getValue();
        LocalDate tilDato = tilDatoDatePicker.getValue();

        Dobbeltrom appRom = rom;

        appRom = (Dobbeltrom) hotel.getRomListe().get(n); //finner dobbeltrom n i lista med rommene til hotellet
        appRom.addDato(fraDato, tilDato); //legger til datoene i rommets opptatt-liste

        overskriftsLabel.setVisible(false);
        fraDatoLabel.setVisible(false);
        tilDatoLabel.setVisible(false);
        searchButton.setVisible(false);
        fraDatoDatePicker.setVisible(false);
        tilDatoDatePicker.setVisible(false);
        enkeltrom1Button.setVisible(false);
        enkeltrom2Button.setVisible(false);
        enkeltrom3Button.setVisible(false);
        enkeltrom4Button.setVisible(false);
        enkeltrom5Button.setVisible(false);
        dobbeltrom1Button.setVisible(false);
        dobbeltrom2Button.setVisible(false);
        dobbeltrom3Button.setVisible(false);
        dobbeltrom4Button.setVisible(false);
        dobbeltrom5Button.setVisible(false);
        this.valgtRom = n+1;
        valgLabel.setVisible(true);
        valgLabel.setText("Du har valgt rom nr " + valgtRom);
        romLabel.setVisible(true);
        romLabel.setText("Dobbeltrom");
        prisLabel.setVisible(true);
        prisLabel.setText("Pris: " + rom.beregnPris(fraDato, tilDato) + ",-");
        datoLabel.setVisible(true);
        datoLabel.setText("Fra: " + fraDato + " Til: " + tilDato);
        telefonLabel.setVisible(true);
        fulltNavnLabel.setVisible(true);
        telefonTextField.setVisible(true);
        fulltNavnTextField.setVisible(true);
        bestillButton.setVisible(true);
        this.bestilling.setFraDato(fraDato);
        this.bestilling.setTilDato(tilDato);
        this.bestilling.setRomnr(valgtRom);
    }

    //metode som lagrer bestillingen til fil og som bytter til en bestillingsbekreftelse (visuelt)
    @FXML
    private void handleBestillButton() {

        boolean validBestilling = true;

        if (this.bestilling.validateNavn(fulltNavnTextField.getText())) {
            this.bestilling.setNavn(fulltNavnTextField.getText());
            
        }
        else {
            validBestilling = false;
            navnValideringLabel.setText("Ugyldig navn");
            navnValideringLabel.setVisible(true);
        }

        if (this.bestilling.validateTelefonnr(this.telefonTextField.getText())){
            this.bestilling.setTelefonnummer(telefonTextField.getText());
        }
        else {
            validBestilling = false;
            telefonValideringsLabel.setText("Ugyldig telefonnummer");
            telefonValideringsLabel.setVisible(true);
        }

        if (validBestilling) {
            telefonValideringsLabel.setVisible(false);
            navnValideringLabel.setVisible(false);
            telefonLabel.setVisible(false);
            fulltNavnLabel.setVisible(false);
            fulltNavnTextField.setVisible(false);
            telefonTextField.setVisible(false);
            bestillButton.setVisible(false);
            valgLabel.setVisible(false);
            prisLabel.setVisible(false);
            romLabel.setVisible(false);
            datoLabel.setVisible(false); 

            this.bestilling.lesFraFil();
            this.bestilling.addBestilling();
            this.bestilling.skrivTilFil();

            bakgrunn.setBackground(new Background(new BackgroundFill(Color.LIGHTGREEN, null, null)));
            bestillingsLabel.setText("Takk for din bestilling! \nDu har bestilt rom nr " + this.valgtRom + "\nDitt bestillingsnummer er " + bestilling.getBestillingsnr());
            bestillingsLabel.setVisible(true);

            LocalDate fraDato = fraDatoDatePicker.getValue();
            LocalDate tilDato = tilDatoDatePicker.getValue();
            this.rom.setRomnr(valgtRom);
            this.rom.addRomBestilling(fraDato, tilDato);
            this.rom.skrivTilFil();
        }

        else {
        }
    }
}

    


    



