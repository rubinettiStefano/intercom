package com.generation.intercom.entities;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class IntercomMessage 
{

     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    private User mittente;
    
    @ManyToOne(fetch = FetchType.EAGER)
    private User destinatario;

    private LocalDateTime timestamp;
    private String titolo;
    private String contenuto;
    private boolean archiviato=false;
}
