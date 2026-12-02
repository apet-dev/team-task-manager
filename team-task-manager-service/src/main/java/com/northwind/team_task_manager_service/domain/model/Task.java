package com.northwind.team_task_manager_service.domain.model;

import com.northwind.team_task_manager_service.domain.exception.InvalidTaskException;

import java.time.Instant;

/**
 * Task business domain model
 * and business behavior methods and validations
 */
public class Task {

    private static final int MAX_TITLE_LENGTH = 200;
    private static final int MAX_DESCRIPTION_LENGTH = 4000;
    private static final int MAX_PRIORITY_LENGTH = 20;
    private static final int MAX_STATUS_LENGTH = 20;

    private final TaskId id;
    private String title;
    private String description;
    private Priority priority;
    private Instant deadline;
    private Status status;
    private String assignee;
    private String createdBy;
    private final Instant createdAt;
    private Instant updatedAt;


    public Task(TaskId id, String title, String description, Priority priority, Instant deadline, Status status,
                String assignee, String createdBy, Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.deadline = deadline;
        this.status = status;
        this.assignee = assignee;
        this.createdBy = createdBy;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    /**
     * Factory method for creating a brand-new Task.
     *
     */
    public static Task create(String title,
                              String description,
                              Priority priority,
                              Instant deadline,
                              Status status,
                              String assignee,
                              String createdBy) {
        validateTitle(title);
        validateDescription(description);
        validatePriority(priority);
        validateStatus(status);

        Instant now = Instant.now();
        return new Task(
                TaskId.generate(), title.trim(), description, priority, deadline,
                status, assignee, createdBy, now, now
        );
    }

    // ---- Validation ----------------------------------------------------------

    private static void validateTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new InvalidTaskException("Task title must not be blank");
        }
        if (title.trim().length() > MAX_TITLE_LENGTH) {
            throw new InvalidTaskException("Task title must not exceed " + MAX_TITLE_LENGTH + " characters");
        }
    }

    private static void validateDescription(String description) {
        if (description != null && description.length() > MAX_DESCRIPTION_LENGTH) {
            throw new InvalidTaskException("Task description must not exceed " + MAX_DESCRIPTION_LENGTH + " characters");
        }
    }

    private static void validatePriority(Priority priority) {
        if (priority != null && priority.name().length() > MAX_PRIORITY_LENGTH) {
            throw new InvalidTaskException("Task priority must not exceed " + MAX_PRIORITY_LENGTH + " characters");
        }
    }

    private static void validateStatus(Status status) {
        if (status != null && status.name().length() > MAX_STATUS_LENGTH) {
            throw new InvalidTaskException("Task status must not exceed " + MAX_STATUS_LENGTH + " characters");
        }
    }

    // ---- Business behavior -------------------------------------------------

    public void rename(String newTitle) {
        validateTitle(newTitle);
        this.title = newTitle.trim();
        touch();
    }

    public void updateDescription(String newDescription) {
        validateDescription(newDescription);
        this.description = newDescription;
        touch();
    }

    private void touch() {
        this.updatedAt = Instant.now();
    }

    public TaskId getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public Instant getDeadline() {
        return deadline;
    }

    public void setDeadline(Instant deadline) {
        this.deadline = deadline;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public String getAssignee() {
        return assignee;
    }

    public void setAssignee(String assignee) {
        this.assignee = assignee;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Task task)) return false;
        return id.equals(task.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

}
