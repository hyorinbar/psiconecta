package br.com.ifba.psiconecta.usuario.dao;

import br.com.ifba.psiconecta.usuario.entity.Paciente;
import br.com.ifba.psiconecta.usuario.entity.Usuario;

public interface PacienteIDao {

    Paciente save(Paciente paciente);

    void delete(Paciente paciente);

    Paciente findByUsuario(Usuario usuario);
}