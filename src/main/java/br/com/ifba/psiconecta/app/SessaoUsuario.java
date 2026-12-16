package br.com.ifba.psiconecta.app;

import br.com.ifba.psiconecta.usuario.entity.Paciente;
import br.com.ifba.psiconecta.usuario.entity.Psicologo;
import br.com.ifba.psiconecta.usuario.entity.Usuario;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;

@Component
@Getter
@Setter
public class SessaoUsuario {

    private Usuario usuario;
    private Paciente paciente;     // null se a conta não tem esse perfil
    private Psicologo psicologo;   // null se a conta não tem esse perfil

    public void limpar() {
        usuario = null;
        paciente = null;
        psicologo = null;
    }
}
