package com.ArielRomero.App.Note.controllers;


import com.ArielRomero.App.Note.dtos.NoteRequestDTO;
import com.ArielRomero.App.Note.dtos.NoteResponseDTO;
import com.ArielRomero.App.Note.services.NoteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("app/v1/notes")
public class NoteController {

    /*
    Acá debo hacer los endpoints para el manejo de notas.
    1- Crear notas
    2- Listar notas
    3- Actualizar notas
    4- Borrar notas
     */

    private final NoteService noteService;

}
