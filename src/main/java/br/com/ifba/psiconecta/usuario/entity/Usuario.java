package br.com.ifba.psiconecta.usuario.entity;

import br.com.ifba.psiconecta.infrastructure.entity.PersistenceEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "usuario")
@Getter
@Setter
public class Usuario extends PersistenceEntity {

    @Column(nullable = false, length = 120)
    private String nome;

    @Column(nullable = false, length = 11)
    private String cpf;

    // FORA DAS AULAS: LocalDate (tipo de data do Java moderno)
    @Column(name = "data_nascimento", nullable = false)
    private LocalDate dataNascimento;

    // FORA DAS AULAS: @Enumerated (grava o enum como texto no banco)
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private Genero genero;

    @Column(nullable = false, length = 120)
    private String email;

    @Column(nullable = false, length = 50)
    private String login;

    @Column(nullable = false, length = 100)
    private String senha;
}