package se.iths.sofia.blogapp.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

@Entity
@Getter
@Setter
public class BlogPost {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Titel får inte vara tom")
    @Size(max = 200, message = "Titel får inte vara längre än 200 tecken")
    private String title;

    @NotBlank(message = "Innehåll får inte vara tomt")
    private String content;

    private String author;

    @Column(name = "image_url")
    private String imageUrl;

    private LocalDateTime createdAt;

    public String getFormattedCreatedAt() {
        if (createdAt == null) return "";
        return createdAt.format(DateTimeFormatter.ofPattern("dd MMMM yyyy HH:mm", new Locale("sv")));
    }

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }
}
