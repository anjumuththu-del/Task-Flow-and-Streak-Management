package com.streak.entity;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Data
public class Task {
@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
private String title;
private LocalDate createdDate;

@ManyToOne
@JoinColumn(name="user_id")
private User user;
}