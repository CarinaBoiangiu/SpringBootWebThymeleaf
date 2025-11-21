package com.studenti.SpringBootWebThymeleaf.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Getter
@Entity
@Table(name = "carti")
public class Carte {
    @Id
    @Column(length = 10)
    private String isbn;
    private String titlu;
    private String autor;

    public Carte(String isbn, String titlu, String autor){
        this.isbn = isbn;
        this.titlu = titlu;
        this.autor = autor;
    }
}
