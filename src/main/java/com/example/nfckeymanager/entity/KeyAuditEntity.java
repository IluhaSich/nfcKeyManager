package com.example.nfckeymanager.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "key_audit")
public class KeyAuditEntity {
    private Long id;
    private KeyEntity key;
    private UserEntity user;
    private KeyAction action;
    private LocalDateTime actionTime;



    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long getId() {
        return id;
    }
    @ManyToOne(optional = false)
    public KeyEntity getKey() {
        return key;
    }
    @ManyToOne(optional = false)
    public UserEntity getUser() {
        return user;
    }
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    public KeyAction getAction() {
        return action;
    }
    @Column(nullable = false)
    public LocalDateTime getActionTime() {
        return actionTime;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setKey(KeyEntity key) {
        this.key = key;
    }

    public void setUser(UserEntity user) {
        this.user = user;
    }

    public void setAction(KeyAction action) {
        this.action = action;
    }

    public void setActionTime(LocalDateTime actionTime) {
        this.actionTime = actionTime;
    }
}
