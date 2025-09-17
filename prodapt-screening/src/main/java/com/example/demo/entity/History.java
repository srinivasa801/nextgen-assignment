package com.example.demo.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

/**
 *
 * @author srinivasa
 */

@Entity
@Table(name = "history_info")
public class History {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String original;

    private String result;

    private LocalDateTime timestamp;

    public History() {}

    public History(String original, String result, LocalDateTime timestamp) {
        this.original = original;
        this.result = result;
        this.timestamp = timestamp;
    }

    public Long getId() {
        return id;
    }

    public String getOriginal() {
        return original;
    }

    public String getResult() {
        return result;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }


}