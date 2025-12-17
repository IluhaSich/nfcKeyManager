package com.example.nfckeymanager.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "keys")
public class KeyEntity {
    private Long id;
    private String roomNumber;
    private AccessLevel accessLevel;
    private UserEntity owner;
    private LocalDateTime takenAt;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long getId() {
        return id;
    }

    @Column(nullable = false, unique = true)

    public String getRoomNumber() {
        return roomNumber;
    }

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    public AccessLevel getAccessLevel() {
        return accessLevel;
    }

    @ManyToOne
    @JoinColumn(name = "owner_id")
    public UserEntity getOwner() {
        return owner;
    }

    public LocalDateTime getTakenAt() {
        return takenAt;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public void setAccessLevel(AccessLevel accessLevel) {
        this.accessLevel = accessLevel;
    }

    public void setOwner(UserEntity owner) {
        this.owner = owner;
    }

    public void setTakenAt(LocalDateTime takenAt) {
        this.takenAt = takenAt;
    }
}
