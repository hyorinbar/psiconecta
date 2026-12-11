package br.com.ifba.psiconecta.usuario.service;

import br.com.ifba.psiconecta.infrastructure.exception.NegocioException;
import br.com.ifba.psiconecta.usuario.dao.PacienteIDao;
import br.com.ifba.psiconecta.usuario.dao.PsicologoIDao;
import br.com.ifba.psiconecta.usuario.entity.Paciente;
import br.com.ifba.psiconecta.usuario.entity.Psicologo;
import br.com.ifba.psiconecta.usuario.entity.Usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PerfilService implements PerfilIService {

    private final UsuarioIService usuarioService;
    private final PacienteIDao pacienteDao;
    private final PsicologoIDao psicologoDao;

    @Override
    public Paciente cadastrarPaciente(Usuario novoUsuario) {
        Usuario salvo = usuarioService.cadastrar(novoUsuario);
        return criarPaciente(salvo);
    }

    @Override
    public Psicologo cadastrarPsicologo(Usuario novoUsuario, String crp) {
        // o CRP é conferido ANTES de gravar a conta, para não deixar conta sem perfil
        String crpValido = validarCrp(crp);
        Usuario salvo = usuarioService.cadastrar(novoUsuario);
        return criarPsicologo(salvo, crpValido);
    }

    @Override
    public Paciente adicionarPerfilPaciente(Usuario usuario) {
        if (pacienteDao.findByUsuario(usuario) != null) {
            throw new NegocioException("Você já possui perfil de paciente.");
        }
        return criarPaciente(usuario);
    }

    @Override
    public Psicologo adicionarPerfilPsicologo(Usuario usuario, String crp) {
        if (psicologoDao.findByUsuario(usuario) != null) {
            throw new NegocioException("Você já possui perfil de psicólogo.");
        }
        return criarPsicologo(usuario, validarCrp(crp));
    }

    @Override
    public Paciente buscarPaciente(Usuario usuario) {
        return pacienteDao.findByUsuario(usuario);
    }

    @Override
    public Psicologo buscarPsicologo(Usuario usuario) {
        return psicologoDao.findByUsuario(usuario);
    }

    private Paciente criarPaciente(Usuario usuario) {
        Paciente paciente = new Paciente();
        paciente.setUsuario(usuario);
        return pacienteDao.save(paciente);
    }

    private Psicologo criarPsicologo(Usuario usuario, String crp) {
        Psicologo psicologo = new Psicologo();
        psicologo.setUsuario(usuario);
        psicologo.setCrp(crp);
        return psicologoDao.save(psicologo);
    }

    private String validarCrp(String crp) {
        if (crp == null || crp.isBlank()) {
            throw new NegocioException("O CRP é obrigatório para ser psicólogo.");
        }
        String limpo = crp.trim();
        if (!limpo.matches("\\d{2}/\\d{4,6}")) {
            throw new NegocioException("CRP inválido. Use o formato 00/00000.");
        }
        if (psicologoDao.existsByCrp(limpo)) {
            throw new NegocioException("Este CRP já está cadastrado.");
        }
        return limpo;
    }
}