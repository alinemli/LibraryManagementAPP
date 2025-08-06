package com.tpe.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Getter
@Setter
@Entity
@Table(name = "t_book")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Long id;

    @NotBlank(message = "Kitap ismi boşluk olamaz!!!")
    @Column(nullable = false)
    private String title;

    @NotBlank(message = "Yazar ismi boşluk olamaz!!!")
    @Size(min = 2,max = 50,message = "Yazar ismi en az 2 en fazla 50 karakter olabilir!")
    @Column(nullable = false)
    private String author;

    @NotBlank(message = "Lütfen geçerli bir yayın yılı giriniz!!!")
    @Column(nullable = false)
    private String publicationYear;

    @ManyToOne//fk ekler--EAGER
    @JsonIgnore
    private Owner owner;//bu kitap hangi üyede

}
