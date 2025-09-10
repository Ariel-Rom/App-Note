package com.ArielRomero.App.Note.repositories;

import com.ArielRomero.App.Note.models.NoteEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NoteRepository extends JpaRepository <NoteEntity, Long> {
}
