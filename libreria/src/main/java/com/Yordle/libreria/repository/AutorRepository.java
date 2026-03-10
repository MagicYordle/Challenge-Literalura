package com.Yordle.libreria.repository;

import com.Yordle.libreria.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AutorRepository extends JpaRepository<Autor, Long> {

    List<Autor> findByNacimientoLessThanEqualAndFallecimientoGreaterThanEqual(
            Integer nacimiento,
            Integer fallecimiento
    );
}