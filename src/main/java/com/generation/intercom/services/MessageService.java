package com.generation.intercom.services;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.generation.intercom.dtos.MessageInputDto;
import com.generation.intercom.dtos.MessageOutputDto;
import com.generation.intercom.entities.IntercomMessage;
import com.generation.intercom.entities.User;
import com.generation.intercom.repositories.MessageRepo;
import com.generation.intercom.repositories.UserRepo;

@Service
public class MessageService 
{
    @Autowired
    MessageRepo mRepo;
    @Autowired
    UserRepo uRepo;

    public void convertToMessageAndSave(MessageInputDto dto)
    {
        IntercomMessage m = new IntercomMessage();
        
        User destinatario = uRepo.findByUsername(dto.getUsernameReceiver());
        User mittente = uRepo.findByUsername(dto.getUsernameSender());

        m.setDestinatario(destinatario);
        m.setMittente(mittente);
        m.setContenuto(dto.getContent());
        m.setTitolo(dto.getTitle());
        m.setTimestamp(LocalDateTime.now());
        mRepo.save(m);
    }

    public List<MessageOutputDto> leggiMieiMessaggi(String username) 
    {
         User u = uRepo.findByUsername(username);
         return u.getMessaggiRicevuti().stream().map(m-> convertToDto(m)).sorted((m1,m2)->m2.getTimeStamp().compareTo(m1.getTimeStamp())).toList();
    }

    private MessageOutputDto convertToDto(IntercomMessage m)
    {
        MessageOutputDto dto = new MessageOutputDto();
        dto.setId(m.getId());
        dto.setUsernameSender(m.getMittente().getUsername());
        dto.setArchiviato(m.isArchiviato());
        dto.setContent(m.getContenuto());
        dto.setTitle(m.getTitolo());
        dto.setTimeStamp(m.getTimestamp());
        return dto;
    }
}
