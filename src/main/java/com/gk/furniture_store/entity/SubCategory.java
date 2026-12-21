package com.gk.furniture_store.entity;

import com.gk.furniture_store.entity.Status;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name="sub_categories")
public class SubCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Long id;

    @Column(name="name")
    @NotBlank(message="Name cannot be empty")
    @Size(min=5, max=100, message = "Name must be between 2 and 100 characters")
    private String name;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category_id;

    @Enumerated(EnumType.STRING)
    @Column(name="status")
    private Status status;

    @CreationTimestamp
    @Column(name="created_at")
    private LocalDateTime createdAt;

    public SubCategory() {
    }

    public SubCategory(String name, Category category_id, Status status) {
        this.name = name;
        this.category_id = category_id;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public Category getCategory_id() {
        return category_id;
    }

    public void setCategory_id(Category category_id) {
        this.category_id = category_id;
    }
}
