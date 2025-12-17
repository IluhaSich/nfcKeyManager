package com.example.nfckeymanager.repository;

import com.example.nfckeymanager.entity.KeyAuditEntity;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface KeyAuditRepository extends CrudRepository<KeyAuditEntity, Long> {

    @Query("""
        select a from KeyAuditEntity a
        where a.key.id = :keyId
        order by a.actionTime desc
    """)
    List<KeyAuditEntity> findByKeyId(Long keyId);
}
