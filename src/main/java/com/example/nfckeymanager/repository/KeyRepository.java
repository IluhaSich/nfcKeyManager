package com.example.nfckeymanager.repository;

import com.example.nfckeymanager.entity.KeyEntity;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface KeyRepository extends CrudRepository<KeyEntity, Long> {

    @Query("""
        select k from KeyEntity k
        where k.owner is not null
    """)
    List<KeyEntity> findAllTakenKeys();
    KeyEntity findByRoomNumber(String roomNumber);
}
