package org.andrxserver.wellow.database.repos;

import org.andrxserver.wellow.database.schemas.ToDo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ToDoRepository extends JpaRepository<ToDo, Integer> {
}
