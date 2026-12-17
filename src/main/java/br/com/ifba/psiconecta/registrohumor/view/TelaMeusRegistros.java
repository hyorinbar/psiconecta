package br.com.ifba.psiconecta.registrohumor.view;

import br.com.ifba.psiconecta.registrohumor.entity.Humor;
import br.com.ifba.psiconecta.registrohumor.entity.RegistroHumor;
import br.com.ifba.psiconecta.registrohumor.controller.RegistroHumorIController;
import br.com.ifba.psiconecta.app.SessaoUsuario;
import br.com.ifba.psiconecta.usuario.view.TelaMenuPaciente;

import javax.swing.*;
import java.awt.*;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Lazy;

@Component
@Lazy
public class TelaMeusRegistros extends JFrame {

        private final SessaoUsuario sessao;
        private final RegistroHumorIController controller;
        private final ApplicationContext contexto;

        public TelaMeusRegistros(
                SessaoUsuario sessao,
                RegistroHumorIController controller,
                ApplicationContext contexto) {

            this.sessao = sessao;
            this.controller = controller;
            this.contexto = contexto;

            initComponents();
            configurarPainelRegistros();
            carregarRegistros();

            setLocationRelativeTo(null);
        }


    private void configurarPainelRegistros() {
        registrospanel.setBackground(Color.WHITE);
        registrospanel.setLayout(
                new BoxLayout(registrospanel, BoxLayout.Y_AXIS)
        );

        registrosScroll.setViewportView(registrospanel);
        registrosScroll.getVerticalScrollBar().setUnitIncrement(16);
        
        registrosScroll.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_ALWAYS
        );
    }


    private void carregarRegistros() {
        registrospanel.removeAll();

        if (sessao.getPaciente() == null) {
            adicionarMensagem("Nenhum paciente conectado.");
        } else {

            List<RegistroHumor> registros
                    = controller.listarPorPaciente(sessao.getPaciente());

            System.out.println("Paciente ID: "
                    + sessao.getPaciente().getId());

            System.out.println("Quantidade de registros encontrados: "
                    + registros.size());

            if (registros.isEmpty()) {
                adicionarMensagem("Você ainda não possui registros de humor.");
            } else {
                for (RegistroHumor registro : registros) {

                    System.out.println("Registro ID: " + registro.getId());

                    registrospanel.add(criarCartaoRegistro(registro));
                    registrospanel.add(Box.createVerticalStrut(12));
                }
            }
        }

        registrospanel.revalidate();
        registrospanel.repaint();
    }


    private JPanel criarCartaoRegistro(RegistroHumor registro) {
        JPanel cartao = new JPanel(new BorderLayout(8, 8));

        cartao.setBackground(new Color(240, 248, 252));
        cartao.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(158, 207, 241)),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        cartao.setAlignmentX(0.0f);
        cartao.setMaximumSize(new Dimension(Integer.MAX_VALUE, 160));

        JLabel lblHumor = new JLabel(formatarHumor(registro.getHumor()));
        lblHumor.setFont(new Font("SansSerif", Font.BOLD, 17));
        lblHumor.setForeground(new Color(38, 108, 159));

        DateTimeFormatter formato =
                DateTimeFormatter.ofPattern("dd/MM/yyyy 'às' HH:mm");

        JLabel lblData = new JLabel(
                registro.getDataRegistro().format(formato)
        );

        lblData.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblData.setForeground(Color.GRAY);

        String descricao = registro.getDescricao();

        if (descricao == null || descricao.isBlank()) {
            descricao = "Nenhuma descrição informada.";
        }

        JTextArea txtDescricao = new JTextArea(descricao);
        txtDescricao.setFont(new Font("SansSerif", Font.PLAIN, 14));
        txtDescricao.setForeground(Color.DARK_GRAY);
        txtDescricao.setBackground(new Color(240, 248, 252));
        txtDescricao.setLineWrap(true);
        txtDescricao.setWrapStyleWord(true);
        txtDescricao.setEditable(false);
        txtDescricao.setFocusable(false);

        JPanel conteudo = new JPanel(new BorderLayout(5, 5));
        conteudo.setBackground(new Color(240, 248, 252));

        conteudo.add(lblHumor, BorderLayout.NORTH);
        conteudo.add(txtDescricao, BorderLayout.CENTER);
        conteudo.add(lblData, BorderLayout.SOUTH);

        cartao.add(conteudo, BorderLayout.CENTER);
        
        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        botoes.setBackground(new Color(240, 248, 252));

        JButton editarbtn = new JButton("Editar");
        JButton excluirbtn = new JButton("Excluir");

        editarbtn.addActionListener(e -> editarRegistro(registro));
        excluirbtn.addActionListener(e -> excluirRegistro(registro));

        botoes.add(editarbtn);
        botoes.add(excluirbtn);

        cartao.add(botoes, BorderLayout.SOUTH);


        return cartao;
    }
    
        private void editarRegistro(RegistroHumor registro) {

        JComboBox<Humor> humorBox = new JComboBox<>(Humor.values());
        humorBox.setSelectedItem(registro.getHumor());

        JTextArea descricaoArea = new JTextArea(
                registro.getDescricao(), 5, 25
        );
        descricaoArea.setLineWrap(true);
        descricaoArea.setWrapStyleWord(true);

        JScrollPane scroll = new JScrollPane(descricaoArea);

        Object[] campos = {
            "Selecione o humor:", humorBox,
            "Descrição:", scroll
        };

        int opcao = JOptionPane.showConfirmDialog(
                this,
                campos,
                "Editar registro",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (opcao != JOptionPane.OK_OPTION) {
            return;
        }

        try {
            controller.atualizar(
                    registro.getId(),
                    sessao.getPaciente(),
                    (Humor) humorBox.getSelectedItem(),
                    descricaoArea.getText()
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Registro atualizado com sucesso!"
            );

            carregarRegistros();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao atualizar registro: " + e.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
        
    private void excluirRegistro(RegistroHumor registro) {

        int opcao = JOptionPane.showConfirmDialog(
                this,
                "Deseja realmente excluir este registro?",
                "Confirmar exclusão",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (opcao != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            controller.excluir(
                    registro.getId(),
                    sessao.getPaciente()
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Registro excluído com sucesso!"
            );

            carregarRegistros();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao excluir registro: " + e.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private String formatarHumor(Humor humor) {
        switch (humor) {
            case MUITO_TRISTE:
                return "Muito triste";
            case TRISTE:
                return "Triste";
            case NEUTRO:
                return "Neutro";
            case BEM:
                return "Bem";
            case MUITO_BEM:
                return "Muito bem";
            default:
                return "Não identificado";
        }
    }

    private void adicionarMensagem(String mensagem) {
        JLabel label = new JLabel(mensagem);
        label.setFont(new Font("SansSerif", Font.PLAIN, 15));
        label.setForeground(Color.GRAY);

        registrospanel.add(Box.createVerticalStrut(40));

      registrospanel.add(label);
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel = new javax.swing.JPanel();
        voltarbtn = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        registrosScroll = new javax.swing.JScrollPane();
        registrospanel = new javax.swing.JPanel();
        background = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Login Page");
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panel.setBackground(new java.awt.Color(38, 108, 159));

        voltarbtn.setBackground(new java.awt.Color(51, 192, 199));
        voltarbtn.setFont(new java.awt.Font("Tholoth", 1, 14)); // NOI18N
        voltarbtn.setForeground(new java.awt.Color(255, 255, 255));
        voltarbtn.setText("Voltar");
        voltarbtn.addActionListener(this::voltarbtnActionPerformed);

        jLabel1.setFont(new java.awt.Font("sansserif", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/logo3.png"))); // NOI18N
        jLabel1.setText("PsiConecta - Meus Registros");

        javax.swing.GroupLayout registrospanelLayout = new javax.swing.GroupLayout(registrospanel);
        registrospanel.setLayout(registrospanelLayout);
        registrospanelLayout.setHorizontalGroup(
            registrospanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 654, Short.MAX_VALUE)
        );
        registrospanelLayout.setVerticalGroup(
            registrospanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 271, Short.MAX_VALUE)
        );

        registrosScroll.setViewportView(registrospanel);

        javax.swing.GroupLayout panelLayout = new javax.swing.GroupLayout(panel);
        panel.setLayout(panelLayout);
        panelLayout.setHorizontalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelLayout.createSequentialGroup()
                .addGap(70, 70, 70)
                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(voltarbtn)
                    .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel1)
                        .addComponent(registrosScroll, javax.swing.GroupLayout.PREFERRED_SIZE, 656, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(64, Short.MAX_VALUE))
        );
        panelLayout.setVerticalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(registrosScroll, javax.swing.GroupLayout.PREFERRED_SIZE, 273, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(voltarbtn)
                .addContainerGap(39, Short.MAX_VALUE))
        );

        getContentPane().add(panel, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 80, 790, 450));

        background.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/BG.png"))); // NOI18N
        getContentPane().add(background, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1070, 600));

        setSize(new java.awt.Dimension(1070, 629));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void voltarbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_voltarbtnActionPerformed
    dispose();

        TelaMenuPaciente tela =
                contexto.getBean(TelaMenuPaciente.class);

        tela.setLocationRelativeTo(null);
        tela.setVisible(true);
    }//GEN-LAST:event_voltarbtnActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel background;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel panel;
    private javax.swing.JScrollPane registrosScroll;
    private javax.swing.JPanel registrospanel;
    private javax.swing.JButton voltarbtn;
    // End of variables declaration//GEN-END:variables
}
