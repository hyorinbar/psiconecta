package br.com.ifba.psiconecta.usuario.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "paciente")
public class Paciente extends Perfil {
}
