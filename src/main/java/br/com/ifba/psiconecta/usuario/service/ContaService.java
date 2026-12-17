package br.com.ifba.psiconecta.usuario.service;

import br.com.ifba.psiconecta.infrastructure.exception.NegocioException;
import br.com.ifba.psiconecta.registrohumor.dao.RegistroHumorIDao;
import br.com.ifba.psiconecta.usuario.dao.PacienteIDao;
import br.com.ifba.psiconecta.usuario.dao.PsicologoIDao;
import br.com.ifba.psiconecta.usuario.dao.UsuarioIDao;
import br.com.ifba.psiconecta.usuario.entity.Paciente;
import br.com.ifba.psiconecta.usuario.entity.Psicologo;
import br.com.ifba.psiconecta.usuario.entity.Usuario;
import br.com.ifba.psiconecta.vinculo.dao.VinculoIDao;
import br.com.ifba.psiconecta.vinculo.entity.StatusVinculo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class ContaService implements ContaIService {

    private final UsuarioIService usuarioService;
    private final UsuarioIDao usuarioDao;
    private final PacienteIDao pacienteDao;
    private final PsicologoIDao psicologoDao;
    private final VinculoIDao vinculoDao;
    private final RegistroHumorIDao registroDao;

    @Override
    @Transactional
    public void excluirConta(Usuario usuario, String senha) {
        if (usuario == null || usuario.getId() == null) {
            throw new NegocioException("Usuário não informado.");
        }
        confirmarSenha(usuario, senha);

        Paciente paciente = pacienteDao.findByUsuario(usuario);
        Psicologo psicologo = psicologoDao.findByUsuario(usuario);
        exigirSemVinculoAtivo(paciente, psicologo);

        // ordem importa: primeiro quem aponta para o perfil, depois o perfil, por fim o usuário
        if (paciente != null) {
            registroDao.deleteByPaciente(paciente);
            vinculoDao.deleteByPaciente(paciente);
            pacienteDao.delete(paciente);
        }
        if (psicologo != null) {
            vinculoDao.deleteByPsicologo(psicologo);
            psicologoDao.delete(psicologo);
        }
        usuarioDao.delete(usuario);

        log.info("Conta do usuário {} excluída", usuario.getId());
    }

    private void confirmarSenha(Usuario usuario, String senha) {
        try {
            Usuario confirmado = usuarioService.autenticar(usuario.getLogin(), senha);
            if (!confirmado.getId().equals(usuario.getId())) {
                throw new NegocioException("Senha incorreta.");
            }
        } catch (NegocioException e) {
            log.warn("Exclusão de conta recusada para o usuário {}: senha incorreta", usuario.getId());
            throw new NegocioException("Senha incorreta.");
        }
    }

    private void exigirSemVinculoAtivo(Paciente paciente, Psicologo psicologo) {
        if (paciente != null && vinculoDao.existsByPacienteAndStatus(paciente, StatusVinculo.ATIVO)) {
            throw new NegocioException("Você tem um vínculo ativo como paciente. "
                    + "Peça ao seu psicólogo para encerrá-lo antes de excluir a conta.");
        }
        if (psicologo != null && vinculoDao.existsByPsicologoAndStatus(psicologo, StatusVinculo.ATIVO)) {
            throw new NegocioException("Você tem pacientes vinculados. "
                    + "Encerre os vínculos ativos antes de excluir a conta.");
        }
    }
}
