
package br.com.ifba.psiconecta.registrohumor.dao;

import br.com.ifba.psiconecta.registrohumor.entity.RegistroHumor;
import br.com.ifba.psiconecta.usuario.entity.Paciente;

import java.util.List;
import java.util.Optional;

public interface RegistroHumorIDao {

    RegistroHumor save(RegistroHumor registro);

    Optional<RegistroHumor> findById(Long id);

    void deleteById(Long id);

    void deleteByPaciente(Paciente paciente);

    List<RegistroHumor> findByPacienteOrderByDataRegistroDesc(
            Paciente paciente
    );
}

