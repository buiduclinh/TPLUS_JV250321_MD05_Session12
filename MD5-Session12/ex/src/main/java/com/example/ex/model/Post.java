package com.example.ex.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "posts")
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String content;

    private String image;

    private LocalDate createdDate = LocalDate.now();

    @ManyToOne(optional = false)
    private User user;

    @ManyToOne
    private User friend; // Nếu bạn bè viết hộ

    // Getters, setters, constructors
}
