package br.com.ifba.psiconecta;

import br.com.ifba.psiconecta.usuario.view.TelaLogin;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class PsiconectaApplication {

    public static void main(String[] args) {
        // headless(false): permite abrir janelas Swing junto com o Spring
        ConfigurableApplicationContext context = new SpringApplicationBuilder(PsiconectaApplication.class)
                .headless(false)
                .run(args);

        java.awt.EventQueue.invokeLater(() -> context.getBean(TelaLogin.class).setVisible(true));
    }
}
