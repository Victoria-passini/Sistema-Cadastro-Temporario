package com.example.sistemacadastrotemporario;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;


@Repository // aqui eu estou avisando que algo vai ser guarado

    public interface UsuarioRepository extends CrudRepository<Usuario, Long>{

    }

