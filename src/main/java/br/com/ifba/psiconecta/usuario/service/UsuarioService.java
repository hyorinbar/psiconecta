package br.com.ifba.psiconecta.usuario.service;

import br.com.ifba.psiconecta.infrastructure.exception.NegocioException;
import br.com.ifba.psiconecta.infrastructure.util.CpfValidador;
import br.com.ifba.psiconecta.usuario.dao.UsuarioIDao;
import br.com.ifba.psiconecta.usuario.entity.Usuario;
import java.time.LocalDate;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService implements UsuarioIService {

    private final UsuarioIDao dao;

    @Override
    public Usuario cadastrar(Usuario usuario) {
        validar(usuario);

        usuario.setNome(usuario.getNome().trim());
        usuario.setCpf(CpfValidador.somenteDigitos(usuario.getCpf()));
        usuario.setEmail(usuario.getEmail().trim());
        usuario.setLogin(usuario.getLogin().trim());

        if (dao.existsByLogin(usuario.getLogin())) {
            throw new NegocioException("Este login já está em uso.");
        }
        if (dao.existsByEmail(usuario.getEmail())) {
            throw new NegocioException("Este e-mail já está cadastrado.");
        }
        if (dao.existsByCpf(usuario.getCpf())) {
            throw new NegocioException("Este CPF já está cadastrado.");
        }

        return dao.save(usuario);
    }

    @Override
    public Usuario autenticar(String login, String senha) {
        Usuario usuario = (login == null) ? null : dao.findByLogin(login.trim());

        // mesma mensagem para login e senha errados: não revela qual dos dois falhou
        if (usuario == null || senha == null || !senha.equals(usuario.getSenha())) {
            throw new NegocioException("Login ou senha inválidos.");
        }
        return usuario;
    }

    private void validar(Usuario u) {
        if (u == null) {
            throw new NegocioException("Dados do usuário não informados.");
        }
        if (vazio(u.getNome())) {
            throw new NegocioException("Informe o nome.");
        }
        if (!CpfValidador.valido(u.getCpf())) {
            throw new NegocioException("CPF inválido.");
        }
        if (u.getDataNascimento() == null) {
            throw new NegocioException("Informe a data de nascimento.");
        }
        if (u.getDataNascimento().isAfter(LocalDate.now())) {
            throw new NegocioException("A data de nascimento não pode ser futura.");
        }
        if (u.getGenero() == null) {
            throw new NegocioException("Informe o gênero.");
        }
        if (vazio(u.getEmail()) || !u.getEmail().contains("@")) {
            throw new NegocioException("E-mail inválido.");
        }
        if (vazio(u.getLogin()) || u.getLogin().trim().length() < 4) {
            throw new NegocioException("O login deve ter pelo menos 4 caracteres.");
        }
        if (vazio(u.getSenha()) || u.getSenha().length() < 8) {
            throw new NegocioException("A senha deve ter pelo menos 8 caracteres.");
        }
    }

    private boolean vazio(String texto) {
        return texto == null || texto.isBlank();
    }
}