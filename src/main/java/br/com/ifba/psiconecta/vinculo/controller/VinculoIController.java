package br.com.ifba.psiconecta.vinculo.controller;

import br.com.ifba.psiconecta.usuario.entity.Paciente;
import br.com.ifba.psiconecta.usuario.entity.Psicologo;
import br.com.ifba.psiconecta.vinculo.entity.Vinculo;
import java.util.List;

public interface VinculoIController {

    List<Psicologo> buscarPsicologos(String nome);

    Vinculo solicitar(Paciente paciente, Psicologo psicologo);

    Vinculo aceitar(Long vinculoId, Psicologo psicologo);

    Vinculo recusar(Long vinculoId, Psicologo psicologo);

    Vinculo encerrar(Long vinculoId, Psicologo psicologo);

    List<Vinculo> listarDoPaciente(Paciente paciente);

    List<Vinculo> listarDoPsicologo(Psicologo psicologo);
}