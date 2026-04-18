package org.example.domain;

import jakarta.persistence.*;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotBlank(message = "Username must not be empty.")
    @Size(min = 3, max = 30, message = "Username must be at least 3 characters and at most 30 characters long.")
    @Pattern(
      regexp = "^[a-zA-Zа-яА-ЯёЁ0-9_]+$",
      message = "Username can only contain letters, digits, and underscores."
    )
    @Column(name = "username", nullable = false, unique = true, length = 30)
    private String username;

    @OneToMany(
            mappedBy = "user",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY
    )
    private List<Product> products = new ArrayList<>();

    @Override
    public String toString() {
        return "User{id=" + id + ", username='" + username + "'}";
    }
}
