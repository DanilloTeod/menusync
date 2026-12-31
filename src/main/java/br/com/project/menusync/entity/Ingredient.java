package br.com.project.menusync.entity;

import jakarta.persistence.*;

import lombok.*;

@Getter
@Entity // entidade persistente, cada instancia persistida de Ingredient
        // representará um registro da tabela

@Table(name = "ingredient") // define o nome da tabela
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Ingredient {

    @Id // PK
    @GeneratedValue(strategy = GenerationType.IDENTITY) // gerado automaticamente, geração de identificadores pelo db
    private Long id;

    @Column(nullable = false, unique = true) // define coluna, impede nomes nulos e impede duplicados
    private String name;

    @Setter
    private boolean available; // must not be final, because the available cant be const

    public Ingredient(String name, boolean available) {
        if(name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name must not be null or blank.");
        }

        this.name = name;
        this.available = available;
    }

}
