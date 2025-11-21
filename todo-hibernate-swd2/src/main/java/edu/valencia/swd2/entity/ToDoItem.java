package edu.valencia.swd2.entity;

import javax.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "todo_items")
public class ToDoItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(length = 1000)
    private String description;

    private LocalDate dueDate;

    @Column(nullable = false)
    private boolean completed = false;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    public ToDoItem() {}

    public ToDoItem(String title, LocalDate dueDate) {
        this.title = title;
        this.dueDate = dueDate;
        this.createdAt = LocalDateTime.now();
    }

    public ToDoItem(String title, String description) {
        this.title = title;
        this.description = description;
    }

    public Long getId() { return id; }

    public String getTitle() { return title; }
    public ToDoItem setTitle(String title) { this.title = title; return this; }

    public String getDescription() { return description; }
    public ToDoItem setDescription(String description) { this.description = description; return this; }

    public LocalDate getDueDate() { return dueDate; }
    public ToDoItem setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
        return this;
    }

    public boolean isCompleted() { return completed; }
    public ToDoItem setCompleted(boolean completed) { this.completed = completed; return this; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public ToDoItem setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }

    @Override
    public String toString() {
        return "ToDoItem{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", dueDate=" + dueDate +
                ", completed=" + completed +
                ", createdAt=" + createdAt +
                '}';
    }
}
