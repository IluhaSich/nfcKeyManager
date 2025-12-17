package com.example.nfckeymanager.repository;

import com.example.nfckeymanager.entity.UserEntity;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<UserEntity, String> {
}
