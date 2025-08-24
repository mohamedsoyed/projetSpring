package com.stageb2m.ticketservice.models;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Lob;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Attachment {

    private String filename;
    //Format de l'attachment : "pdf", "jpg", "png"...
    private String mimeType;
    //Format globale de l'attachment : "application/pdf", "image/jpeg", "image/png"...
    private String format;
    //Contenu de pièce jointe
    @Lob
    private byte[] content;
}