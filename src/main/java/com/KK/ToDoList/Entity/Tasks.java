package com.KK.ToDoList.Entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "tasks")
@Data
@NoArgsConstructor
public class Tasks {

    @NonNull
    private ObjectId id;
    private String content;
    private String title;
    private boolean completed;

}
