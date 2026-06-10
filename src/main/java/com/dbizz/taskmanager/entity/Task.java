package com.dbizz.taskmanager.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.CurrentTimestamp;

import java.time.Clock;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name="tasks")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,length = 100)
    @NonNull
    private String title;

    @Column(length = 500)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false,length = 20)
    @NonNull
    private Status status;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false,length = 20)
    @NonNull
    private Priority priority;

    @CreationTimestamp
    @Column(nullable = false,updatable = false)
    private LocalDateTime createdAt;

    @CurrentTimestamp
    @Column(nullable = false,updatable = true)
    private LocalDateTime updatedAt;

    private LocalDateTime dueDate;
    private LocalDateTime completedAt;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name="user_id")
    private User user;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name="category_id")
    private Category category;

    @ManyToMany(fetch = FetchType.EAGER,cascade = {CascadeType.PERSIST,CascadeType.MERGE})
    @JoinTable(
            name = "task_tags",
            joinColumns = @JoinColumn(name="task_id"),
            inverseJoinColumns = @JoinColumn(name="tag_id")
    )
    private Set<Tag> tags=new HashSet<>();

    public void setDueDate(LocalDateTime dueDate) {
        if(dueDate == null) {
            this.dueDate=null;
            return;
        }

        dueDate = dueDate.atZone(ZoneId.of("UTC")).toLocalDateTime();
        if(dueDate.isBefore(this.createdAt)){
            throw new IllegalArgumentException("dueDate must be after createdAt");
        }
        this.dueDate = dueDate;
    }

    public void setCompletedAt(LocalDateTime completedAt) {
        if(completedAt == null) {
           this.completedAt=null;
           return;
        }

        completedAt = completedAt.atZone(ZoneId.of("UTC")).toLocalDateTime();
        if(completedAt.isBefore(this.updatedAt)) {
            throw new IllegalArgumentException("completedAt must be after updatedAt");
        }

        this.completedAt = completedAt;
    }
}
