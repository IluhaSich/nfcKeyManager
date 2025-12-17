package com.example.nfckeymanager;

import com.example.nfckeymanager.entity.*;
import com.example.nfckeymanager.repository.KeyAuditRepository;
import com.example.nfckeymanager.repository.KeyRepository;
import com.example.nfckeymanager.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;
import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(UserRepository userRepository,
                               KeyRepository keyRepository,
                               KeyAuditRepository auditRepository) {

        return args -> {

            if (userRepository.count() > 0) {
                return; // чтобы не дублировать
            }

            // ====================
            // 👤 Пользователи
            // ====================
            UserEntity u1 = new UserEntity();
            u1.setId("816b35fc");
            u1.setFullName("Сычев Илья Дмитриевич");
            u1.setGroupName("УВП-412");
            u1.setCourse(4);
            u1.setAccessLevel(AccessLevel.STUDENT);

            UserEntity u2 = new UserEntity();
            u2.setId("NFC-1002");
            u2.setFullName("Петров Петр");
            u2.setGroupName("ИС-21");
            u2.setCourse(3);
            u2.setAccessLevel(AccessLevel.STUDENT);

            UserEntity u3 = new UserEntity();
            u3.setId("NFC-2001");
            u3.setFullName("Сидоров Сидор");
            u3.setGroupName("Преподаватели");
            u3.setCourse(null);
            u3.setAccessLevel(AccessLevel.TEACHER);

            UserEntity u4 = new UserEntity();
            u4.setId("NFC-3001");
            u4.setFullName("Александров Алексей");
            u4.setGroupName("ИТ");
            u4.setCourse(null);
            u4.setAccessLevel(AccessLevel.TECH_SPECIALIST);

            UserEntity u5 = new UserEntity();
            u5.setId("NFC-3002");
            u5.setFullName("Егоров Евгений");
            u5.setGroupName("ИТ");
            u5.setCourse(null);
            u5.setAccessLevel(AccessLevel.TECH_SPECIALIST);

            userRepository.saveAll(List.of(u1, u2, u3, u4, u5));

            // ====================
            // 🔑 Ключи
            // ====================
            KeyEntity k101 = new KeyEntity();
            k101.setRoomNumber("101");
            k101.setAccessLevel(AccessLevel.STUDENT);

            KeyEntity k102 = new KeyEntity();
            k102.setRoomNumber("102");
            k102.setAccessLevel(AccessLevel.STUDENT);

            KeyEntity k305 = new KeyEntity();
            k305.setRoomNumber("305");
            k305.setAccessLevel(AccessLevel.TEACHER);

            KeyEntity kLab = new KeyEntity();
            kLab.setRoomNumber("LAB");
            kLab.setAccessLevel(AccessLevel.TECH_SPECIALIST);

            KeyEntity kServer = new KeyEntity();
            kServer.setRoomNumber("SERVER");
            kServer.setAccessLevel(AccessLevel.TECH_SPECIALIST);

            keyRepository.saveAll(List.of(k101, k102, k305, kLab, kServer));

            // ====================
            // 🕒 История взаимодействий
            // ====================
            LocalDateTime now = LocalDateTime.now();

            // Создаем цикл использования ключей
            UserEntity[] users = {u1, u2, u3, u4, u5};
            KeyEntity[] keys = {k101, k102, k305, kLab, kServer};

            for (int day = 2; day >= 0; day--) {
                for (int i = 0; i < users.length; i++) {
                    UserEntity user = users[i];
                    KeyEntity key = keys[i % keys.length];

                    LocalDateTime takeTime = now.minusDays(day).minusHours(i * 2L);
                    takeKey(user, key, takeTime, auditRepository);

                    LocalDateTime returnTime = takeTime.plusHours(1);
                    returnKey(user, key, returnTime, auditRepository);
                }
            }

            // Дополнительные действия, чтобы несколько пользователей одновременно держали ключи
            takeKey(u1, k101, now.minusHours(5), auditRepository);
            takeKey(u2, k102, now.minusHours(4), auditRepository);
            takeKey(u3, k305, now.minusHours(3), auditRepository);
            takeKey(u4, kLab, now.minusHours(2), auditRepository);
            takeKey(u5, kServer, now.minusHours(1), auditRepository);

            keyRepository.saveAll(List.of(k101, k102, k305, kLab, kServer));
        };
    }

    // ====================
    // Вспомогательные методы без конструктора
    // ====================
    private void takeKey(UserEntity user, KeyEntity key, LocalDateTime time, KeyAuditRepository auditRepo) {
        key.setOwner(user);
        key.setTakenAt(time);

        KeyAuditEntity audit = new KeyAuditEntity();
        audit.setKey(key);
        audit.setUser(user);
        audit.setAction(KeyAction.TAKE);
        audit.setActionTime(time);

        auditRepo.save(audit);
    }

    private void returnKey(UserEntity user, KeyEntity key, LocalDateTime time, KeyAuditRepository auditRepo) {
        key.setOwner(null);
        key.setTakenAt(null);

        KeyAuditEntity audit = new KeyAuditEntity();
        audit.setKey(key);
        audit.setUser(user);
        audit.setAction(KeyAction.RETURN);
        audit.setActionTime(time);

        auditRepo.save(audit);
    }
}
