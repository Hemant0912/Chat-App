package com.hemant.projects.chat_app.repository;

import com.hemant.projects.chat_app.entity.Room;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface RoomRepository extends MongoRepository<Room, String> {

    // get room using room id
    Room findByRoomId(String roomId);
}
