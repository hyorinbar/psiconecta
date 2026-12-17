package br.com.ifba.psiconecta.vinculo.dao;

import br.com.ifba.psiconecta.usuario.entity.Paciente;
import br.com.ifba.psiconecta.usuario.entity.Psicologo;
import br.com.ifba.psiconecta.vinculo.entity.StatusVinculo;
import br.com.ifba.psiconecta.vinculo.entity.Vinculo;
import java.util.List;
import java.util.Optional;

public interface VinculoIDao {

    Vinculo save(Vinculo vinculo);

    Optional<Vinculo> findById(Long id);

    boolean existsByPacienteAndPsicologoAndStatus(Paciente paciente, Psicologo psicologo, StatusVinculo status);

    boolean existsByPacienteAndStatus(Paciente paciente, StatusVinculo status);

    boolean existsByPsicologoAndStatus(Psicologo psicologo, StatusVinculo status);

    void deleteByPaciente(Paciente paciente);

    void deleteByPsicologo(Psicologo psicologo);

    List<Vinculo> findByPacienteOrderByDataSolicitacaoDesc(Paciente paciente);

    List<Vinculo> findByPsicologoOrderByDataSolicitacaoDesc(Psicologo psicologo);
}
