package org.andrxserver.wellow.database;

import org.andrxserver.wellow.database.repos.ToDoRepository;
import org.andrxserver.wellow.database.repos.UserRepository;
import org.andrxserver.wellow.database.schemas.ToDo;
import org.andrxserver.wellow.database.schemas.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ToDoManager {

    @Autowired
    private ToDoRepository toDoRepository;

    public void saveToDo(ToDo toDo) {
        toDoRepository.save(toDo);
    }

    public void deleteToDo(ToDo toDo) {
        toDoRepository.delete(toDo);
    }

    public List<ToDo> getToDosByUser(User user) {
        List<ToDo> toDos = new ArrayList<>();
        for(ToDo toDo : toDoRepository.findAll()) {
            if(toDo.getOwningUserId() == user.getId()) {
                toDos.add(toDo);
            }
        }
        return toDos;
    }

    public Optional<ToDo> findToDoById(int id) {
        return toDoRepository.findById(id);
    }
}
