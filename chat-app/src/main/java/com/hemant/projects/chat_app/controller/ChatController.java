package com.hemant.projects.chat_app.controller;

import com.hemant.projects.chat_app.entity.Message;
import com.hemant.projects.chat_app.entity.Room;
import com.hemant.projects.chat_app.payload.MessageRequest;
import com.hemant.projects.chat_app.repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("api/v1/chat")
@RequiredArgsConstructor
public class ChatController {

    private RoomRepository roomRepository;

    // for sending and receiving messages
    @MessageMapping("/sendMessage/{roomId}")
    @SendTo("/topic/room/{roomId}")
    public Message sendMessage(
        @DestinationVariable String roomId,
        @RequestBody MessageRequest request) {

        // find room
         Room room = roomRepository.findByRoomId(request.getRoomId());

        // create message object
         Message message = new Message();
         message.setContent(request.getContent());
         message.setSender(request.getSender());
         message.setTimeStamp(LocalDateTime.now());

         if (room!=null) {
             // save message in DB
             room.getMessages().add(message);
             roomRepository.save(room);
         } else {
             throw new RuntimeException("Room not found");
         }
        // 👉 THIS MESSAGE IS SENT TO ALL SUBSCRIBERS
         return message;
    }

}
