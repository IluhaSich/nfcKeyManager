package com.example.nfckeymanager.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")
public class UserEntity {

    private String id;
    private String fullName;
    private String groupName;
    private Integer course;
    private AccessLevel accessLevel;
    private List<KeyEntity> takenKeys = new ArrayList<>();

    @Id
    @Column(length = 64)
    public String getId() {
        return id;
    }

    @Column(nullable = false)
    public String getFullName() {
        return fullName;
    }

    public String getGroupName() {
        return groupName;
    }

    public Integer getCourse() {
        return course;
    }

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    public AccessLevel getAccessLevel() {
        return accessLevel;
    }

    @OneToMany(mappedBy = "owner")
    public List<KeyEntity> getTakenKeys() {
        return takenKeys;
    }

    // setters
    public void setId(String id) {
        this.id = id;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public void setCourse(Integer course) {
        this.course = course;
    }

    public void setAccessLevel(AccessLevel accessLevel) {
        this.accessLevel = accessLevel;
    }

    public void setTakenKeys(List<KeyEntity> takenKeys) {
        this.takenKeys = takenKeys;
    }
}

