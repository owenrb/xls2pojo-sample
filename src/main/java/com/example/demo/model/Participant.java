package com.example.demo.model;

import java.util.Date;
import lombok.Data;
import jakarta.persistence.*;

@Entity
@Table(name = "participants")
@Data
public class Participant {
    @Id
    private int sn;
    private String firstName;
    private String lastName;
    private String address;
    private Date birthday;
    private float score;
    private boolean active;

}