package org.andrxserver.wellow.database.repos;

import org.andrxserver.wellow.database.schemas.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer> {
}
