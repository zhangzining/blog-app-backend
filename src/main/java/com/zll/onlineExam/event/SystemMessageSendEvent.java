package com.zll.onlineExam.event;


import com.zll.onlineExam.pojo.in.MessageDtoIn;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

@Getter
public class SystemMessageSendEvent extends ApplicationEvent {

    private final MessageDtoIn messageDtoIn;

    public SystemMessageSendEvent(Object source,MessageDtoIn messageDtoIn) {
        super(source);
        this.messageDtoIn = messageDtoIn;
    }
}
