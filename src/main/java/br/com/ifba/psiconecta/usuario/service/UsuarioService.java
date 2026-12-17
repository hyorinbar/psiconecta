package br.com.ifba.psiconecta.usuario.service;

import br.com.ifba.psiconecta.infrastructure.exception.NegocioException;
import br.com.ifba.psiconecta.infrastructure.util.CpfValidador;
import br.com.ifba.psiconecta.usuario.dao.UsuarioIDao;
import br.com.ifba.psiconecta.usuario.entity.Usuario;
import java.time.LocalDate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class UsuarioService implements UsuarioIService {

    private final UsuarioIDao dao;

    // campo já inicializado: o @RequiredArgsConstructor não o inclui no construtor
    private final PasswordEncoder encoder = new BCryptPasswordEncoder();

    @Override
    @Transactional
    public Usuario cadastrar(Usuario usuario) {
        log.info("Cadastrando usuário com login '{}'", usuario == null ? null : usuario.getLogin());
        validar(usuario);

        usuario.setNome(usuario.getNome().trim());
        usuario.setCpf(CpfValidador.somenteDigitos(usuario.getCpf()));
        usuario.setEmail(usuario.getEmail().trim());
        usuario.setLogin(usuario.getLogin().trim());

        if (dao.existsByLogin(usuario.getLogin())) {
            log.warn("Cadastro recusado: login '{}' já em uso", usuario.getLogin());
            throw new NegocioException("Este login já está em uso.");
        }
        if (dao.existsByEmail(usuario.getEmail())) {
            throw new NegocioException("Este e-mail já está cadastrado.");
        }
        if (dao.existsByCpf(usuario.getCpf())) {
            throw new NegocioException("Este CPF já está cadastrado.");
        }

        // a senha nunca é gravada em texto puro
        usuario.setSenha(encoder.encode(usuario.getSenha()));

        Usuario salvo = dao.save(usuario);
        log.info("Usuário cadastrado com id {}", salvo.getId());
        return salvo;
    }

    @Override
    @Transactional(readOnly = true)
    public Usuario autenticar(String login, String senha) {
        Usuario usuario = (login == null) ? null : dao.findByLogin(login.trim());

        // mesma mensagem para login e senha errados: não revela qual dos dois falhou
        if (usuario == null || senha == null || !encoder.matches(senha, usuario.getSenha())) {
            log.warn("Falha de autenticação para o login '{}'", login);
            throw new NegocioException("Login ou senha inválidos.");
        }
        log.info("Usuário '{}' autenticado", usuario.getLogin());
        return usuario;
    }

    @Override
    @Transactional(readOnly = true)
    public Usuario buscarPorId(Long id) {
        if (id == null) {
            throw new NegocioException("Usuário não informado.");
        }
        return dao.findById(id).orElseThrow(() -> new NegocioException("Usuário não encontrado."));
    }

    @Override
    @Transactional
    public Usuario atualizar(Usuario dados) {
        if (dados == null || dados.getId() == null) {
            throw new NegocioException("Usuário não informado.");
        }
        Usuario atual = buscarPorId(dados.getId());
        validarEditaveis(dados);

        String nome = dados.getNome().trim();
        String email = dados.getEmail().trim();
        String login = dados.getLogin().trim();

        Usuario comEmail = dao.findByEmail(email);
        if (comEmail != null && !comEmail.getId().equals(atual.getId())) {
            throw new NegocioException("Este e-mail já está cadastrado.");
        }
        Usuario comLogin = dao.findByLogin(login);
        if (comLogin != null && !comLogin.getId().equals(atual.getId())) {
            throw new NegocioException("Este login já está em uso.");
        }

        atual.setNome(nome);
        atual.setDataNascimento(dados.getDataNascimento());
        atual.setGenero(dados.getGenero());
        atual.setEmail(email);
        atual.setLogin(login);

        Usuario salvo = dao.save(atual);
        log.info("Dados do usuário {} atualizados", salvo.getId());
        return salvo;
    }

    @Override
    @Transactional
    public void alterarSenha(Long id, String senhaAtual, String novaSenha) {
        Usuario usuario = buscarPorId(id);

        if (senhaAtual == null || !encoder.matches(senhaAtual, usuario.getSenha())) {
            log.warn("Troca de senha recusada para o usuário {}: senha atual incorreta", id);
            throw new NegocioException("A senha atual está incorreta.");
        }
        if (vazio(novaSenha) || novaSenha.length() < 8) {
            throw new NegocioException("A nova senha deve ter pelo menos 8 caracteres.");
        }
        if (encoder.matches(novaSenha, usuario.getSenha())) {
            throw new NegocioException("A nova senha deve ser diferente da atual.");
        }

        usuario.setSenha(encoder.encode(novaSenha));
        dao.save(usuario);
        log.info("Senha do usuário {} alterada", id);
    }

    private void validarEditaveis(Usuario u) {
        if (vazio(u.getNome())) {
            throw new NegocioException("Informe o nome.");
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