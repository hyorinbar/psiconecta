package br.com.ifba.psiconecta.usuario.controller;

import br.com.ifba.psiconecta.usuario.entity.Paciente;
import br.com.ifba.psiconecta.usuario.entity.Psicologo;
import br.com.ifba.psiconecta.usuario.entity.Usuario;

public interface PerfilIController {

    Paciente cadastrarPaciente(Usuario novoUsuario);

    Psicologo cadastrarPsicologo(Usuario novoUsuario, String crp);

    Paciente adicionarPerfilPaciente(Usuario usuario);

    Psicologo adicionarPerfilPsicologo(Usuario usuario, String crp);

    Paciente buscarPaciente(Usuario usuario);

    Psicologo buscarPsicologo(Usuario usuario);
}