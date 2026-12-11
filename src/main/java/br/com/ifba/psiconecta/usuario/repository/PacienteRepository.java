package br.com.ifba.psiconecta.usuario.repository;

import br.com.ifba.psiconecta.usuario.dao.PacienteIDao;
import br.com.ifba.psiconecta.usuario.entity.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PacienteRepository extends JpaRepository<Paciente, Long>, PacienteIDao {
}
