package br.com.ifba.psiconecta.registrohumor.repository;

import br.com.ifba.psiconecta.registrohumor.dao.RegistroHumorIDao;
import br.com.ifba.psiconecta.registrohumor.entity.RegistroHumor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RegistroHumorRepository
        extends JpaRepository<RegistroHumor, Long>, RegistroHumorIDao {
} 