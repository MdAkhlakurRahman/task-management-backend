package com.example.taskmanager.entity;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

    @Entity
    @Table(
            name = "tasks",
            indexes = {
                    @Index(name = "idx_status", columnList = "status"),
                    @Index(name = "idx_created_at", columnList = "createdAt")
            }
    )
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public class Task {


        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @NotBlank(message = "Title is required")
        @Size(max = 100)
        @Column(nullable = false, length = 100)
        private String title;

        @Size(max = 255)
        private String description;

        @NotBlank(message = "Status is required")
        @Column(nullable = false)
        private String status; // TODO, IN_PROGRESS, DONE

        @Column(nullable = false)
        private LocalDateTime createdAt;

        @Column(nullable = false)
        private LocalDateTime updatedAt;

        @PrePersist
        protected void onCreate() {
            this.createdAt = LocalDateTime.now();
            this.updatedAt = LocalDateTime.now();
        }

        @PreUpdate
        protected void onUpdate() {
            this.updatedAt = LocalDateTime.now();
        }
    }
