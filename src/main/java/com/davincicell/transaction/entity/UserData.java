package com.davincicell.transaction.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "user_data")
@Setter
@Data
public class UserData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    @Column(unique=true)
    private String email;
    @OneToMany(mappedBy="user")
    @JsonIgnore
    private List<Transaction> transactions;

}
