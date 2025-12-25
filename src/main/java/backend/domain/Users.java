package backend.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.micronaut.serde.annotation.Serdeable;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.util.HashSet;
import java.util.Set;

import static jakarta.persistence.GenerationType.AUTO;

@Serdeable
@Entity
@Table(name = "users", schema = "s466855")

public class Users {
    @Id //указание на первичный ключ
    @GeneratedValue(strategy = AUTO)
    private Long id;

    @NotNull
    @Column(name = "username", nullable = false, unique = true)
    private String username;

    @NotNull
    @Column(name = "name", nullable = false)
    private String name;

    @NotNull
    @Column(name = "last_name", nullable = false)
    private String lastName;

    @NotNull
    @Column(name = "password_hash", nullable = false)
    private String passwordHash;

    @JsonIgnore
    @OneToMany(mappedBy = "user")
    private Set<Results> results = new HashSet<>();

    public Users() {}

    public Users(@NotNull String username,
                 @NotNull String name,
                 @NotNull String lastName,
                 @NotNull String passwordHash) {
        this.username = username;
        this.name = name;
        this.lastName = lastName;
        this.passwordHash = passwordHash;
    }


    public Long getId() {return id;}
    public String getUsername() {return username;}
    public String getName() {return name;}
    public  String getLastName() {return lastName;}
    public String getPasswordHash() {return passwordHash;}
    public Set<Results> getResults() {return results;}

    public void setId(Long id) {this.id = id;}
    public void setUsername(String username) {this.username = username;}
    public void setName(String name) {this.name = name;}
    public void setLastName(String lastName) {this.lastName = lastName;}
    public void setPasswordHash(String passwordHash) {this.passwordHash = passwordHash;}
    public void setResults(Set<Results> results) {this.results = results;}

    //добавление результата
    public void addResult(Results result) {
        results.add(result);
        result.setUser(this);
    }

    //удаление результата
    public void rmResult(Results result) {
        results.remove(result);
        result.setUser(null);
    }

    @Override
    public String toString() {
        return "Results{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", name='" + name + '\'' +
                ", last_name='" + lastName + '\'' +
                ", name='" + name + '\'' +
                ", password='" + passwordHash + '\'' +
                '}';
    }
}

/*CREATE TABLE IF NOT EXISTS users (
    id SERIAL PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    name VARCHAR(100) NOT NULL,
    last_name VARCHAR (100) NOT NULL,
    password_hash VARCHAR(255) NOT NULL

); */
