package com.generation.intercom.dtos;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MessageOutputDto 
{
    private Long id;
    private String usernameSender;
    private boolean archiviato;
    private LocalDateTime timeStamp;
    private String title;
    private String content;
}
