package br.com.ifba.psiconecta.vinculo.service;

import br.com.ifba.psiconecta.usuario.entity.Paciente;
import br.com.ifba.psiconecta.usuario.entity.Psicologo;
import br.com.ifba.psiconecta.vinculo.entity.Vinculo;
import java.util.List;

public interface VinculoIService {

    List<Psicologo> buscarPsicologos(String nome);

    Vinculo solicitar(Paciente paciente, Psicologo psicologo);

    Vinculo aceitar(Long vinculoId, Psicologo psicologo);

    Vinculo recusar(Long vinculoId, Psicologo psicologo);

    Vinculo encerrar(Long vinculoId, Psicologo psicologo);

    List<Vinculo> listarDoPaciente(Paciente paciente);

    List<Vinculo> listarDoPsicologo(Psicologo psicologo);

    boolean existeVinculoAtivo(Paciente paciente, Psicologo psicologo);
}