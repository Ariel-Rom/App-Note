package com.ArielRomero.App.Note.services;

import com.ArielRomero.App.Note.repositories.NoteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NoteService {

    /*
    Acá debo hacer la lógica de negocio para la app de notas que serán llamadas
    por los controllers.
    1-CreateNote
    2-UpdateNote
    3-ReadNote
    4-DeleteNote
     */

    private final NoteRepository noteRepository;




}
