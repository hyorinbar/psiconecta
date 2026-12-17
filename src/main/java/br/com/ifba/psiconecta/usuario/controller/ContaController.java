package br.com.ifba.psiconecta.usuario.controller;

import br.com.ifba.psiconecta.usuario.entity.Usuario;
import br.com.ifba.psiconecta.usuario.service.ContaIService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class ContaController implements ContaIController {

    private final ContaIService service;

    @Override
    public void excluirConta(Usuario usuario, String senha) {
        service.excluirConta(usuario, senha);
    }
}
