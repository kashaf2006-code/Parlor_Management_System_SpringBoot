package com.example.simple_project.Entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Parlor_Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private double amount;
    private LocalDate bookingDate;
    private String makeupType;

    // Required by JPA
    public Parlor_Customer() {
    }

    // Id is left out because the database generates it
    public Parlor_Customer(String name, String email, double amount,
                           LocalDate bookingDate, String makeupType) {
        this.name = name;
        this.email = email;
        this.amount = amount;
        this.bookingDate = bookingDate;
        this.makeupType = makeupType;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public LocalDate getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(LocalDate bookingDate) {
        this.bookingDate = bookingDate;
    }

    public String getMakeupType() {
        return makeupType;
    }

    public void setMakeupType(String makeupType) {
        this.makeupType = makeupType;
    }
}