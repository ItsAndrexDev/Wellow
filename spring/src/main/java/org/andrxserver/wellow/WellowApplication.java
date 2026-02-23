package org.andrxserver.wellow;

import org.andrxserver.wellow.database.ToDoManager;
import org.andrxserver.wellow.database.UserManager;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class WellowApplication {
    public static ToDoManager toDoManager;
    public static UserManager userManager;

	public static void main(String[] args) {

		ApplicationContext context = SpringApplication.run(WellowApplication.class, args);
        toDoManager = context.getBean(ToDoManager.class);
        userManager = context.getBean(UserManager.class);
	}

}
