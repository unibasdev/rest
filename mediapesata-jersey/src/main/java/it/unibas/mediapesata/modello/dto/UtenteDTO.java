package it.unibas.mediapesata.modello.dto;

import it.unibas.mediapesata.enums.ERuolo;
import lombok.Data;

@Data
public class UtenteDTO {

    private String email;
    private String nome;
    private String cognome;
    private ERuolo ruolo;

}
