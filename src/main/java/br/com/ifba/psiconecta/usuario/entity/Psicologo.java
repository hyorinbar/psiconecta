package br.com.ifba.psiconecta.usuario.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "psicologo")
@Getter
@Setter
public class Psicologo extends Perfil {

    @Column(nullable = false, length = 20)
    private String crp;
}