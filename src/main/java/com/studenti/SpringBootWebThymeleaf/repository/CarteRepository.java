package com.studenti.SpringBootWebThymeleaf.repository;

import com.studenti.SpringBootWebThymeleaf.entity.Carte;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CarteRepository  extends JpaRepository<Carte, String> {
    List<Carte> findByAutor(String Autor);
}
