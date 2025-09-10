package com.ArielRomero.App.Note.repositories;

import com.ArielRomero.App.Note.models.CategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<CategoryEntity, Long> {
}
