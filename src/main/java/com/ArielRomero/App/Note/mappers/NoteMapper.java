package com.ArielRomero.App.Note.mappers;

import com.ArielRomero.App.Note.dtos.NoteRequestDTO;
import com.ArielRomero.App.Note.dtos.NoteResponseDTO;
import com.ArielRomero.App.Note.models.NoteEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface NoteMapper {

    /*

    Acá pasamos la entidad a DTO y viceversa para así proteger la integridad de los datos

     */

    NoteResponseDTO toNoteDTO(NoteEntity noteEntity);

    NoteEntity fromNoteDTO(NoteRequestDTO noteRequestDTO);


}
