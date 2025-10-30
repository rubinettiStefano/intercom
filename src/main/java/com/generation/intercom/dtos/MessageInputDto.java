package com.generation.intercom.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MessageInputDto 
{
    private String usernameSender;
    private String usernameReceiver;
    private String title;
    private String content;
}
