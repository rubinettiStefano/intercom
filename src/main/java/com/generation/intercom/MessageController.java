package com.generation.intercom;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.generation.intercom.dtos.MessageInputDto;
import com.generation.intercom.dtos.MessageOutputDto;
import com.generation.intercom.repositories.MessageRepo;
import com.generation.intercom.repositories.UserRepo;
import com.generation.intercom.services.MessageService;

@RestController
@RequestMapping("api/messages")
public class MessageController 
{

    @Autowired
    MessageService serv;
 
    @PostMapping
    public void inserisci(@RequestBody MessageInputDto dto)
    {
        serv.convertToMessageAndSave(dto);
    }

    @GetMapping("/{username}")
    public List<MessageOutputDto> mieiMessaggi(@PathVariable String username)
    {
        return serv.leggiMieiMessaggi(username);
    }


}
