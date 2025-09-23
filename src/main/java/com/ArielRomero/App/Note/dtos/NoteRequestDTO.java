package com.ArielRomero.App.Note.dtos;

import com.ArielRomero.App.Note.models.UserEntity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class NoteRequestDTO {

    @NotBlank(message = "Title must not empty")
    @Size(max = 100, message = "Title must not exceed 100 characters")
    private String noteTitle;

    @Size(max = 1000, message = "Text must not exceed 1000 characters")
    private String textNote;

}
