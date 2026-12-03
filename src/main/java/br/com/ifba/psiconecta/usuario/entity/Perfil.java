package br.com.ifba.psiconecta.usuario.entity;

import br.com.ifba.psiconecta.infrastructure.entity.PersistenceEntity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.Setter;

@MappedSuperclass
@Getter
@Setter
public abstract class Perfil extends PersistenceEntity {

    // FORA DAS AULAS: @OneToOne e @JoinColumn (relacionamento entre entidades)
    @OneToOne(optional = false)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;
}