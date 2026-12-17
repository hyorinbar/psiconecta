
package br.com.ifba.psiconecta.registrohumor.view;

import br.com.ifba.psiconecta.registrohumor.entity.Humor;
import br.com.ifba.psiconecta.registrohumor.controller.RegistroHumorIController;

import javax.swing.*;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Lazy;
import br.com.ifba.psiconecta.app.SessaoUsuario;
import br.com.ifba.psiconecta.usuario.view.TelaMenuPaciente;

@Component
@Lazy
public class TelaRegistroHumor extends javax.swing.JFrame {

    private Humor humorSelecionado;
    private final Map<JLabel, Humor> opcoesHumor = new LinkedHashMap<>();

    private final RegistroHumorIController controller;
    private final ApplicationContext contexto;
    private final SessaoUsuario sessao;

    public TelaRegistroHumor(
            SessaoUsuario sessao,
            RegistroHumorIController controller,
            ApplicationContext contexto) {

        this.sessao = sessao;
        this.controller = controller;
        this.contexto = contexto;

        initComponents();
        configurarHumores();
        setLocationRelativeTo(null);
    }

    private void configurarHumores() {

        opcoesHumor.put(lblmuitotriste, Humor.MUITO_TRISTE);
        opcoesHumor.put(lbltriste, Humor.TRISTE);
        opcoesHumor.put(lblneutro, Humor.NEUTRO);
        opcoesHumor.put(lblfeliz, Humor.BEM);
        opcoesHumor.put(lblmuitofeliz, Humor.MUITO_BEM);

        for (JLabel label : opcoesHumor.keySet()) {

            label.setHorizontalAlignment(SwingConstants.CENTER);
            label.setVerticalAlignment(SwingConstants.CENTER);
            label.setCursor(new Cursor(Cursor.HAND_CURSOR));

            label.addMouseListener(new java.awt.event.MouseAdapter() {
                @Override
                public void mouseClicked(java.awt.event.MouseEvent evt) {
                    selecionarHumor(label);
                }
            });
        }
    }

    private void selecionarHumor(JLabel selecionado) {

        humorSelecionado = opcoesHumor.get(selecionado);

        for (JLabel label : opcoesHumor.keySet()) {
            label.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        }

        selecionado.setBorder(
                BorderFactory.createLineBorder(
                        new Color(51, 192, 199), 3, true
                )
        );
    }
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        lblmuitotriste = new javax.swing.JLabel();
        lbltriste = new javax.swing.JLabel();
        lblneutro = new javax.swing.JLabel();
        lblfeliz = new javax.swing.JLabel();
        lblmuitofeliz = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        descricaotxt = new javax.swing.JTextArea();
        salvarregistrobtn = new javax.swing.JButton();
        voltarbtn = new javax.swing.JButton();
        background = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Login Page");
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panel.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("sansserif", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(38, 108, 159));
        jLabel1.setText("Como foi seu dia?");

        jLabel4.setFont(new java.awt.Font("sansserif", 1, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(110, 196, 228));
        jLabel4.setText("Escolha a imagem que melhor representa como você está se sentindo.");

        lblmuitotriste.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/1.png"))); // NOI18N

        lbltriste.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/2.png"))); // NOI18N

        lblneutro.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/3.png"))); // NOI18N

        lblfeliz.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/4.png"))); // NOI18N

        lblmuitofeliz.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/5.png"))); // NOI18N

        jLabel8.setFont(new java.awt.Font("sansserif", 1, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(110, 196, 228));
        jLabel8.setText("Quer contar um pouco sobre o seu dia?");

        descricaotxt.setColumns(20);
        descricaotxt.setRows(5);
        jScrollPane1.setViewportView(descricaotxt);

        salvarregistrobtn.setBackground(new java.awt.Color(51, 192, 199));
        salvarregistrobtn.setFont(new java.awt.Font("Tholoth", 1, 14)); // NOI18N
        salvarregistrobtn.setForeground(new java.awt.Color(255, 255, 255));
        salvarregistrobtn.setText("Salvar Registro");
        salvarregistrobtn.addActionListener(this::salvarregistrobtnActionPerformed);

        voltarbtn.setBackground(new java.awt.Color(51, 192, 199));
        voltarbtn.setFont(new java.awt.Font("Tholoth", 1, 14)); // NOI18N
        voltarbtn.setForeground(new java.awt.Color(255, 255, 255));
        voltarbtn.setText("Voltar");
        voltarbtn.addActionListener(this::voltarbtnActionPerformed);

        javax.swing.GroupLayout panelLayout = new javax.swing.GroupLayout(panel);
        panel.setLayout(panelLayout);
        panelLayout.setHorizontalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelLayout.createSequentialGroup()
                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelLayout.createSequentialGroup()
                        .addGap(54, 54, 54)
                        .addComponent(lblmuitotriste)
                        .addGap(18, 18, 18)
                        .addComponent(lbltriste)
                        .addGap(18, 18, 18)
                        .addComponent(lblneutro)
                        .addGap(18, 18, 18)
                        .addComponent(lblfeliz)
                        .addGap(18, 18, 18)
                        .addComponent(lblmuitofeliz))
                    .addGroup(panelLayout.createSequentialGroup()
                        .addGap(65, 65, 65)
                        .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(panelLayout.createSequentialGroup()
                                .addComponent(voltarbtn)
                                .addGap(18, 18, 18)
                                .addComponent(salvarregistrobtn))
                            .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 661, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel8))))
                    .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(panelLayout.createSequentialGroup()
                            .addGap(278, 278, 278)
                            .addComponent(jLabel1))
                        .addGroup(panelLayout.createSequentialGroup()
                            .addGap(143, 143, 143)
                            .addComponent(jLabel4))))
                .addContainerGap(64, Short.MAX_VALUE))
        );
        panelLayout.setVerticalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelLayout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel4)
                .addGap(30, 30, 30)
                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbltriste)
                    .addComponent(lblmuitotriste)
                    .addComponent(lblneutro)
                    .addComponent(lblfeliz)
                    .addComponent(lblmuitofeliz))
                .addGap(18, 18, 18)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(salvarregistrobtn)
                    .addComponent(voltarbtn))
                .addContainerGap(29, Short.MAX_VALUE))
        );

        getContentPane().add(panel, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 80, 790, 450));

        background.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/BG.png"))); // NOI18N
        getContentPane().add(background, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1070, 600));

        setSize(new java.awt.Dimension(1070, 629));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void salvarregistrobtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_salvarregistrobtnActionPerformed
        if (humorSelecionado == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Selecione como você está se sentindo.",
                    "Atenção",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        if (sessao.getPaciente() == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Não foi possível identificar o paciente logado.",
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        try {

            controller.registrar(
                    sessao.getPaciente(),
                    humorSelecionado,
                    descricaotxt.getText()
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Registro de humor salvo com sucesso!",
                    "Sucesso",
                    JOptionPane.INFORMATION_MESSAGE
            );

            humorSelecionado = null;
            descricaotxt.setText("");

            for (JLabel label : opcoesHumor.keySet()) {
                label.setBorder(
                        BorderFactory.createEmptyBorder(5, 5, 5, 5)
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao salvar registro: " + e.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }//GEN-LAST:event_salvarregistrobtnActionPerformed

    private void voltarbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_voltarbtnActionPerformed
        dispose();

        TelaMenuPaciente tela
                = contexto.getBean(TelaMenuPaciente.class);

        tela.setLocationRelativeTo(null);
        tela.setVisible(true);
    }//GEN-LAST:event_voltarbtnActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel background;
    private javax.swing.JTextArea descricaotxt;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblfeliz;
    private javax.swing.JLabel lblmuitofeliz;
    private javax.swing.JLabel lblmuitotriste;
    private javax.swing.JLabel lblneutro;
    private javax.swing.JLabel lbltriste;
    private javax.swing.JPanel panel;
    private javax.swing.JButton salvarregistrobtn;
    private javax.swing.JButton voltarbtn;
    // End of variables declaration//GEN-END:variables
}
