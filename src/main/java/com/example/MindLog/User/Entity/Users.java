package com.example.MindLog.User.Entity;

import com.example.MindLog.Journal.Entity.Journal;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.UuidGenerator;
import org.hibernate.validator.constraints.UniqueElements;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "users")
public class Users {

    @Id
    @UuidGenerator
    private String id;
    private String name;
    @Column(unique = true)
    private String userName;
    @Column(nullable = false)
    private String password;
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Journal> journals;
}
