package br.com.ifba.psiconecta.usuario.repository;

import br.com.ifba.psiconecta.usuario.dao.PsicologoIDao;
import br.com.ifba.psiconecta.usuario.entity.Psicologo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PsicologoRepository extends JpaRepository<Psicologo, Long>, PsicologoIDao {
}