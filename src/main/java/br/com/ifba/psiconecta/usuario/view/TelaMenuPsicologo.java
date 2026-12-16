package br.com.ifba.psiconecta.usuario.view;

import br.com.ifba.psiconecta.app.SessaoUsuario;
import br.com.ifba.psiconecta.infrastructure.exception.NegocioException;
import br.com.ifba.psiconecta.usuario.controller.PerfilIController;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component 
@Lazy
    public class TelaMenuPsicologo extends JFrame {

        private final SessaoUsuario sessao;
        private final PerfilIController perfilController;
        private final ApplicationContext contexto;

        private final JLabel lblBoasVindas = new JLabel("", JLabel.CENTER);
        private final JPanel painelBotoes = new JPanel(new GridLayout(0, 1, 8, 8));
        private final JButton btnCriarPaciente = new JButton("Criar perfil de paciente");
        private final JButton btnTrocar = new JButton("Trocar para perfil de paciente");
        private final JButton btnSair = new JButton("Sair");

        public TelaMenuPsicologo(SessaoUsuario sessao, PerfilIController perfilController,
                ApplicationContext contexto) {
            super("PsiConecta - Psicólogo");
            this.sessao = sessao;
            this.perfilController = perfilController;
            this.contexto = contexto;

            setDefaultCloseOperation(EXIT_ON_CLOSE);
            setSize(460, 420);
            setLocationRelativeTo(null);

            btnCriarPaciente.addActionListener(e -> criarPerfilPaciente());
            btnTrocar.addActionListener(e -> {
                contexto.getBean(TelaMenuPaciente.class).setVisible(true);
                dispose();
            });
            btnSair.addActionListener(e -> {
                sessao.limpar();
                contexto.getBean(TelaLogin.class).setVisible(true);
                dispose();
            });

            // as funcionalidades do psicólogo (vínculos, registros) entram aqui nos próximos passos
            painelBotoes.add(btnCriarPaciente);
            painelBotoes.add(btnTrocar);
            painelBotoes.add(btnSair);

            JPanel raiz = new JPanel(new BorderLayout(10, 16));
            raiz.setBorder(BorderFactory.createEmptyBorder(16, 24, 16, 24));
            raiz.add(lblBoasVindas, BorderLayout.NORTH);
            raiz.add(painelBotoes, BorderLayout.CENTER);
            setContentPane(raiz);
        }

        @Override
        public void setVisible(boolean visivel) {
            if (visivel) {
                atualizar();
            }
            super.setVisible(visivel);
        }

        private void atualizar() {
            lblBoasVindas.setText("Olá, " + sessao.getUsuario().getNome() + " (Psicólogo)");
            btnCriarPaciente.setVisible(sessao.getPaciente() == null);
            btnTrocar.setVisible(sessao.getPaciente() != null);
        }

        private void criarPerfilPaciente() {
            try {
                perfilController.adicionarPerfilPaciente(sessao.getUsuario());
                sessao.setPaciente(perfilController.buscarPaciente(sessao.getUsuario()));
                JOptionPane.showMessageDialog(this, "Perfil de paciente criado!");
                atualizar();
            } catch (NegocioException e) {
                JOptionPane.showMessageDialog(this, e.getMessage(), "Atenção", JOptionPane.WARNING_MESSAGE);
            }
        }
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel = new javax.swing.JPanel();
        background = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Login Page");
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panel.setBackground(new java.awt.Color(0, 0, 0, 80));

        javax.swing.GroupLayout panelLayout = new javax.swing.GroupLayout(panel);
        panel.setLayout(panelLayout);
        panelLayout.setHorizontalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 620, Short.MAX_VALUE)
        );
        panelLayout.setVerticalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 450, Short.MAX_VALUE)
        );

        getContentPane().add(panel, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 70, 620, 450));

        background.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/BG.png"))); // NOI18N
        getContentPane().add(background, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1070, 600));

        setSize(new java.awt.Dimension(1070, 629));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel background;
    private javax.swing.JPanel panel;
    // End of variables declaration//GEN-END:variables
}
