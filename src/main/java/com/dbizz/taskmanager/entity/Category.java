package com.dbizz.taskmanager.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Clock;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name="categories")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique=true,length = 50)
    @NonNull
    private String name;

    @Column(length = 200)
    private String description;

    @Column(length = 20)
    private String color;

    @CreationTimestamp
    @Column(nullable = false,updatable = false)
    LocalDateTime createdAt;

    @OneToMany(mappedBy = "category", fetch = FetchType.EAGER,cascade = CascadeType.ALL,orphanRemoval = true)
    private Set<Task> tasks = new HashSet<>();

    @Override
    public String toString(){
        return name;
    }
}
