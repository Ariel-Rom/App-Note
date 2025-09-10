package com.ArielRomero.App.Note.repositories;

import com.ArielRomero.App.Note.models.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
}
