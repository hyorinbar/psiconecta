package br.com.ifba.psiconecta.usuario.view;

import br.com.ifba.psiconecta.app.SessaoUsuario;
import br.com.ifba.psiconecta.infrastructure.exception.NegocioException;
import br.com.ifba.psiconecta.infrastructure.util.CpfValidador;
import br.com.ifba.psiconecta.usuario.controller.ContaIController;
import br.com.ifba.psiconecta.usuario.controller.UsuarioIController;
import br.com.ifba.psiconecta.usuario.entity.Genero;
import br.com.ifba.psiconecta.usuario.entity.Usuario;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
    public class TelaMinhaConta extends javax.swing.JFrame {

        private final SessaoUsuario sessao;
        private final UsuarioIController usuarioController;
        private final ContaIController contaController;
        private final ApplicationContext contexto;

        private static final DateTimeFormatter FORMATO_DATA
                = DateTimeFormatter.ofPattern("dd/MM/uuuu");

        private Class<? extends JFrame> telaOrigem = TelaMenuPaciente.class;

        public TelaMinhaConta(
                SessaoUsuario sessao,
                UsuarioIController usuarioController,
                ContaIController contaController,
                ApplicationContext contexto) {

            this.sessao = sessao;
            this.usuarioController = usuarioController;
            this.contaController = contaController;
            this.contexto = contexto;

            initComponents();

            setTitle("PsiConecta - Minha Conta");
            setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            setLocationRelativeTo(null);

            cpftxt.setEditable(false);

            generobox.removeAllItems();

            for (Genero genero : Genero.values()) {
                generobox.addItem(genero.name());
            }

            carregarDados();
        }

        public void abrir(Class<? extends JFrame> origem) {
            this.telaOrigem = origem;
            carregarDados();
            setLocationRelativeTo(null);
            setVisible(true);
        }

        private void carregarDados() {

            Usuario usuario = sessao.getUsuario();

            if (usuario == null) {
                avisar("Nenhum usuário está conectado.");
                return;
            }

            nometxt.setText(usuario.getNome());

            cpftxt.setText(
                    CpfValidador.mascarar(usuario.getCpf())
            );

            if (usuario.getDataNascimento() != null) {
                dataNascimentotxt.setText(
                        usuario.getDataNascimento().format(FORMATO_DATA)
                );
            } else {
                dataNascimentotxt.setText("");
            }

            emailtxt.setText(usuario.getEmail());
            logintxt.setText(usuario.getLogin());

            if (usuario.getGenero() != null) {
                generobox.setSelectedItem(usuario.getGenero().name());
            } else {
                generobox.setSelectedIndex(-1);
            }
        }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        excluirbtn = new javax.swing.JButton();
        alterarsenhabtn = new javax.swing.JButton();
        nometxt = new javax.swing.JTextField();
        voltarbtn = new javax.swing.JButton();
        generobox = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        cpftxt = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        emailtxt = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        dataNascimentotxt = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        salvarbtn = new javax.swing.JButton();
        logintxt = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(229, 255, 255));

        jLabel10.setFont(new java.awt.Font("sansserif", 1, 24)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(38, 108, 159));
        jLabel10.setText("Minha Conta");

        excluirbtn.setBackground(new java.awt.Color(51, 192, 199));
        excluirbtn.setFont(new java.awt.Font("Tholoth", 1, 14)); // NOI18N
        excluirbtn.setForeground(new java.awt.Color(255, 255, 255));
        excluirbtn.setText("Exluir Conta");
        excluirbtn.addActionListener(this::excluirbtnActionPerformed);

        alterarsenhabtn.setBackground(new java.awt.Color(51, 192, 199));
        alterarsenhabtn.setFont(new java.awt.Font("Tholoth", 1, 14)); // NOI18N
        alterarsenhabtn.setForeground(new java.awt.Color(255, 255, 255));
        alterarsenhabtn.setText("Alterar Senha");
        alterarsenhabtn.addActionListener(this::alterarsenhabtnActionPerformed);

        nometxt.setFont(new java.awt.Font("Tholoth", 0, 14)); // NOI18N
        nometxt.addActionListener(this::nometxtActionPerformed);

        voltarbtn.setBackground(new java.awt.Color(51, 192, 199));
        voltarbtn.setFont(new java.awt.Font("Tholoth", 1, 14)); // NOI18N
        voltarbtn.setForeground(new java.awt.Color(255, 255, 255));
        voltarbtn.setText("Voltar");
        voltarbtn.addActionListener(this::voltarbtnActionPerformed);

        generobox.setBackground(new java.awt.Color(92, 225, 230));
        generobox.setFont(new java.awt.Font("Tholoth", 1, 14)); // NOI18N
        generobox.setForeground(new java.awt.Color(255, 255, 255));
        generobox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        generobox.addActionListener(this::generoboxActionPerformed);

        jLabel7.setFont(new java.awt.Font("Tholoth", 1, 16)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(38, 108, 159));
        jLabel7.setText("Gênero");

        cpftxt.setFont(new java.awt.Font("Tholoth", 0, 14)); // NOI18N
        cpftxt.addActionListener(this::cpftxtActionPerformed);

        jLabel6.setFont(new java.awt.Font("Tholoth", 1, 16)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(38, 108, 159));
        jLabel6.setText("Data de Nascimento");

        emailtxt.setFont(new java.awt.Font("Tholoth", 0, 14)); // NOI18N
        emailtxt.addActionListener(this::emailtxtActionPerformed);

        jLabel5.setFont(new java.awt.Font("Tholoth", 1, 16)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(38, 108, 159));
        jLabel5.setText("E-mail");

        dataNascimentotxt.setFont(new java.awt.Font("Tholoth", 0, 14)); // NOI18N
        dataNascimentotxt.addActionListener(this::dataNascimentotxtActionPerformed);

        jLabel4.setFont(new java.awt.Font("Tholoth", 1, 16)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(38, 108, 159));
        jLabel4.setText("CPF");

        salvarbtn.setBackground(new java.awt.Color(51, 192, 199));
        salvarbtn.setFont(new java.awt.Font("Tholoth", 1, 14)); // NOI18N
        salvarbtn.setForeground(new java.awt.Color(255, 255, 255));
        salvarbtn.setText("Salvar Alterações");
        salvarbtn.addActionListener(this::salvarbtnActionPerformed);

        logintxt.setFont(new java.awt.Font("Tholoth", 0, 14)); // NOI18N
        logintxt.addActionListener(this::logintxtActionPerformed);

        jLabel3.setFont(new java.awt.Font("Tholoth", 1, 16)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(38, 108, 159));
        jLabel3.setText("Nome de Usuario");

        jLabel2.setFont(new java.awt.Font("Tholoth", 1, 16)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(38, 108, 159));
        jLabel2.setText("Nome ");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(162, 162, 162)
                .addComponent(jLabel10)
                .addContainerGap(177, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel1Layout.createSequentialGroup()
                    .addGap(100, 100, 100)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jLabel2)
                        .addComponent(jLabel4)
                        .addComponent(jLabel6)
                        .addComponent(jLabel7)
                        .addComponent(jLabel3)
                        .addComponent(jLabel5)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(salvarbtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(alterarsenhabtn, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(excluirbtn, javax.swing.GroupLayout.DEFAULT_SIZE, 136, Short.MAX_VALUE)
                                .addComponent(voltarbtn, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addComponent(emailtxt)
                        .addComponent(logintxt)
                        .addComponent(generobox, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(dataNascimentotxt)
                        .addComponent(cpftxt)
                        .addComponent(nometxt, javax.swing.GroupLayout.PREFERRED_SIZE, 291, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addContainerGap(100, Short.MAX_VALUE)))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel10)
                .addContainerGap(573, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel1Layout.createSequentialGroup()
                    .addGap(43, 43, 43)
                    .addComponent(jLabel2)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(nometxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, 18)
                    .addComponent(jLabel4)
                    .addGap(10, 10, 10)
                    .addComponent(cpftxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, 18)
                    .addComponent(jLabel6)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(dataNascimentotxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, 18)
                    .addComponent(jLabel7)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(generobox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, 18)
                    .addComponent(jLabel3)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(logintxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, 18)
                    .addComponent(jLabel5)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(emailtxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, 18)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(salvarbtn)
                        .addComponent(excluirbtn))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(alterarsenhabtn)
                        .addComponent(voltarbtn))
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void logintxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_logintxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_logintxtActionPerformed

    private void salvarbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_salvarbtnActionPerformed
        try {
            Usuario dados = new Usuario();

            dados.setId(sessao.getUsuario().getId());
            dados.setNome(nometxt.getText().trim());
            dados.setDataNascimento(lerData());

            String generoSelecionado = (String) generobox.getSelectedItem();

            if (generoSelecionado == null) {
                avisar("Selecione um gênero.");
                return;
            }

            dados.setGenero(Genero.valueOf(generoSelecionado));
            dados.setEmail(emailtxt.getText().trim());
            dados.setLogin(logintxt.getText().trim());

            Usuario atualizado = usuarioController.atualizar(dados);

            sessao.setUsuario(atualizado);
            carregarDados();

            JOptionPane.showMessageDialog(
                this,
                "Dados atualizados com sucesso!"
            );

        } catch (NegocioException e) {
            avisar(e.getMessage());
        }
    }//GEN-LAST:event_salvarbtnActionPerformed

    private void dataNascimentotxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dataNascimentotxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_dataNascimentotxtActionPerformed

    private void emailtxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_emailtxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_emailtxtActionPerformed

    private void cpftxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cpftxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cpftxtActionPerformed

    private void generoboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_generoboxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_generoboxActionPerformed

    private void voltarbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_voltarbtnActionPerformed
        contexto.getBean(telaOrigem).setVisible(true);
        dispose();
        }

        // CONVERTER DATA
        private LocalDate lerData() {

            String texto = dataNascimentotxt.getText().trim();

            if (texto.isEmpty()) {
                return null;
            }

            try {

                return LocalDate.parse(texto, FORMATO_DATA);

            } catch (DateTimeParseException e) {

                throw new NegocioException(
                    "Data inválida. Use dd/mm/aaaa."
                );
            }
    }//GEN-LAST:event_voltarbtnActionPerformed

    private void nometxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nometxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_nometxtActionPerformed

    private void alterarsenhabtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_alterarsenhabtnActionPerformed
        JPasswordField senhaAtual = new JPasswordField();
        JPasswordField novaSenha = new JPasswordField();
        JPasswordField confirmarSenha = new JPasswordField();

        Object[] campos = {
            "Senha atual:", senhaAtual,
            "Nova senha:", novaSenha,
            "Confirme a nova senha:", confirmarSenha
        };

        int opcao = JOptionPane.showConfirmDialog(
            this,
            campos,
            "Alterar senha",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
        );

        if (opcao != JOptionPane.OK_OPTION) {
            return;
        }

        String atual = new String(senhaAtual.getPassword());
        String nova = new String(novaSenha.getPassword());
        String confirmacao
        = new String(confirmarSenha.getPassword());

        if (!nova.equals(confirmacao)) {
            avisar("A confirmação da senha não corresponde.");
            return;
        }

        try {

            usuarioController.alterarSenha(
                sessao.getUsuario().getId(),
                atual,
                nova
            );

            JOptionPane.showMessageDialog(
                this,
                "Senha alterada com sucesso!"
            );

        } catch (NegocioException e) {
            avisar(e.getMessage());
        }
    }//GEN-LAST:event_alterarsenhabtnActionPerformed

    private void excluirbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_excluirbtnActionPerformed
        int opcao = JOptionPane.showConfirmDialog(
            this,
            "Tem certeza de que deseja excluir sua conta?\n"
            + "Essa ação poderá remover seus dados, "
            + "vínculos e registros associados.",
            "Excluir conta",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );

        if (opcao != JOptionPane.YES_OPTION) {
            return;
        }

        JPasswordField campoSenha = new JPasswordField();

        int confirmacao = JOptionPane.showConfirmDialog(
            this,
            new Object[]{
                "Digite sua senha para confirmar:",
                campoSenha
            },
            "Confirmar exclusão",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.WARNING_MESSAGE
        );

        if (confirmacao != JOptionPane.OK_OPTION) {
            return;
        }

        String senha
        = new String(campoSenha.getPassword());

        try {

            contaController.excluirConta(
                sessao.getUsuario(),
                senha
            );

            sessao.limpar();

            JOptionPane.showMessageDialog(
                this,
                "Conta excluída com sucesso."
            );

            contexto.getBean(TelaLogin.class).setVisible(true);

            dispose();

        } catch (NegocioException e) {
            avisar(e.getMessage());
        }
    }//GEN-LAST:event_excluirbtnActionPerformed

    private void avisar(String mensagem) {

        JOptionPane.showMessageDialog(
                this,
                mensagem,
                "Atenção",
                JOptionPane.WARNING_MESSAGE
        );
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton alterarsenhabtn;
    private javax.swing.JTextField cpftxt;
    private javax.swing.JTextField dataNascimentotxt;
    private javax.swing.JTextField emailtxt;
    private javax.swing.JButton excluirbtn;
    private javax.swing.JComboBox<String> generobox;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JTextField logintxt;
    private javax.swing.JTextField nometxt;
    private javax.swing.JButton salvarbtn;
    private javax.swing.JButton voltarbtn;
    // End of variables declaration//GEN-END:variables
}
