package com.example.taskmanager;

import com.example.taskmanager.model.Task;
import com.example.taskmanager.repository.TaskRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final TaskRepository taskRepository;

    public DataInitializer(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public void run(String... args) {
        Task t1 = new Task("Set up project structure", "Initialize Maven Spring Boot project", Task.Priority.HIGH);
        t1.setStatus(Task.Status.DONE);

        Task t2 = new Task("Implement REST endpoints", "Create CRUD endpoints for tasks", Task.Priority.HIGH);
        t2.setStatus(Task.Status.IN_PROGRESS);

        Task t3 = new Task("Write unit tests", "Cover service and controller layers", Task.Priority.MEDIUM);

        Task t4 = new Task("Add Swagger documentation", "Document all API endpoints using OpenAPI", Task.Priority.LOW);

        Task t5 = new Task("Deploy to cloud", "Deploy to AWS or Railway", Task.Priority.MEDIUM);

        taskRepository.save(t1);
        taskRepository.save(t2);
        taskRepository.save(t3);
        taskRepository.save(t4);
        taskRepository.save(t5);

        System.out.println("✅ Sample tasks loaded. API is ready at http://localhost:8080/api/tasks");
    }
}
