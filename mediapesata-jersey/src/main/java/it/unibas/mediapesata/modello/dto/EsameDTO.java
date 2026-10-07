package it.unibas.mediapesata.modello.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.PastOrPresent;
import lombok.Data;

import java.time.LocalDate;

@Data
public class EsameDTO {

    private Long id;
    private Long studenteId;
    @NotNull
    private String insegnamento;
    @Min(value = 18, message = "Il voto dev'essere compreso tra 18 e 30")
    @Max(value = 30, message = "Il voto dev'essere compreso tra 18 e 30")
    private int voto;
    private boolean lode;
    @Min(1)
    private int crediti;
    @NotNull @PastOrPresent
    private LocalDate dataRegistrazione;

}
