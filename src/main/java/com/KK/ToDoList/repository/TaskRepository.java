package com.KK.ToDoList.repository;

import com.KK.ToDoList.Entity.Tasks;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface TaskRepository extends MongoRepository<Tasks , ObjectId> {
}
