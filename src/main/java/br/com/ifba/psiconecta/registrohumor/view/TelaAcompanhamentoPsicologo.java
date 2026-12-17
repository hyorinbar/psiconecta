
package br.com.ifba.psiconecta.registrohumor.view;

import br.com.ifba.psiconecta.app.SessaoUsuario;
import br.com.ifba.psiconecta.registrohumor.controller.RegistroHumorIController;
import br.com.ifba.psiconecta.registrohumor.entity.RegistroHumor;
import br.com.ifba.psiconecta.usuario.entity.Paciente;
import br.com.ifba.psiconecta.vinculo.controller.VinculoIController;
import br.com.ifba.psiconecta.vinculo.entity.StatusVinculo;
import br.com.ifba.psiconecta.vinculo.entity.Vinculo;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.util.List;
import java.util.stream.Collectors;
import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.ListSelectionModel;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class TelaAcompanhamentoPsicologo extends JFrame {

    private final SessaoUsuario sessaoUsuario;
    private final VinculoIController vinculoController;
    private final RegistroHumorIController registroHumorController;

    private final DefaultListModel<Paciente> modeloPacientes =
            new DefaultListModel<>();

    private final JList<Paciente> listaPacientes =
            new JList<>(modeloPacientes);

    private final JTextArea areaRegistros = new JTextArea();

    public TelaAcompanhamentoPsicologo(
            SessaoUsuario sessaoUsuario,
            VinculoIController vinculoController,
            RegistroHumorIController registroHumorController) {

        this.sessaoUsuario = sessaoUsuario;
        this.vinculoController = vinculoController;
        this.registroHumorController = registroHumorController;

        configurarTela();
        carregarPacientes();
        configurarSelecao();
    }

    private void configurarTela() {

        setTitle("PsiConecta - Evolução dos pacientes");
        setSize(950, 600);
        setMinimumSize(new Dimension(800, 500));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel painelPrincipal = new JPanel(new BorderLayout(15, 15));
        painelPrincipal.setBackground(Color.WHITE);
        painelPrincipal.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        JLabel titulo = new JLabel("Evolução dos pacientes");
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setForeground(new Color(38, 108, 159));

        JLabel subtitulo = new JLabel(
                "Selecione um paciente para consultar seus registros emocionais."
        );

        JPanel painelTitulo = new JPanel(new BorderLayout(5, 5));
        painelTitulo.setBackground(Color.WHITE);
        painelTitulo.add(titulo, BorderLayout.NORTH);
        painelTitulo.add(subtitulo, BorderLayout.CENTER);

        listaPacientes.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );
        listaPacientes.setFont(new Font("Arial", Font.PLAIN, 14));

        JScrollPane rolagemPacientes = new JScrollPane(listaPacientes);
        rolagemPacientes.setBorder(
                BorderFactory.createTitledBorder("Pacientes com vínculo ativo")
        );

        areaRegistros.setEditable(false);
        areaRegistros.setFont(new Font("Arial", Font.PLAIN, 14));
        areaRegistros.setLineWrap(true);
        areaRegistros.setWrapStyleWord(true);
        areaRegistros.setText("Selecione um paciente para visualizar os registros.");

        JScrollPane rolagemRegistros = new JScrollPane(areaRegistros);
        rolagemRegistros.setBorder(
                BorderFactory.createTitledBorder("Histórico de humor")
        );

        JPanel painelConteudo = new JPanel(new BorderLayout(15, 15));
        painelConteudo.setBackground(Color.WHITE);
        painelConteudo.add(rolagemPacientes, BorderLayout.WEST);
        painelConteudo.add(rolagemRegistros, BorderLayout.CENTER);

        JButton botaoVoltar = new JButton("Voltar");
        botaoVoltar.addActionListener(e -> dispose());

        JPanel painelInferior = new JPanel(new BorderLayout());
        painelInferior.setBackground(Color.WHITE);
        painelInferior.add(botaoVoltar, BorderLayout.WEST);

        painelPrincipal.add(painelTitulo, BorderLayout.NORTH);
        painelPrincipal.add(painelConteudo, BorderLayout.CENTER);
        painelPrincipal.add(painelInferior, BorderLayout.SOUTH);

        add(painelPrincipal);
    }

    private void carregarPacientes() {

        modeloPacientes.clear();

        if (sessaoUsuario.getPsicologo() == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Nenhum psicólogo está conectado à sessão."
            );
            dispose();
            return;
        }

        List<Vinculo> vinculos = vinculoController.listarDoPsicologo(
                sessaoUsuario.getPsicologo()
        );

        List<Paciente> pacientesAtivos = vinculos.stream()
                .filter(v -> v.getStatus() == StatusVinculo.ATIVO)
                .map(Vinculo::getPaciente)
                .distinct()
                .collect(Collectors.toList());

        for (Paciente paciente : pacientesAtivos) {
            modeloPacientes.addElement(paciente);
        }

        listaPacientes.setCellRenderer((lista, paciente, indice,
                selecionado, foco) -> {

            JLabel label = new JLabel(
                    paciente.getUsuario().getNome()
            );

            label.setOpaque(true);
            label.setBorder(
                    BorderFactory.createEmptyBorder(10, 10, 10, 10)
            );

            label.setBackground(
                    selecionado ? new Color(158, 207, 241) : Color.WHITE
            );

            return label;
        });

        if (pacientesAtivos.isEmpty()) {
            areaRegistros.setText(
                    "Você ainda não possui pacientes com vínculo ativo."
            );
        }
    }

    private void configurarSelecao() {

        listaPacientes.addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                Paciente paciente = listaPacientes.getSelectedValue();

                if (paciente != null) {
                    carregarRegistros(paciente);
                }
            }
        });
    }

    private void carregarRegistros(Paciente paciente) {

        try {

            List<RegistroHumor> registros =
                    registroHumorController.listarPorPacienteVinculado(
                            paciente,
                            sessaoUsuario.getPsicologo()
                    );

            StringBuilder texto = new StringBuilder();

            if (registros.isEmpty()) {
                texto.append("Este paciente ainda não possui registros de humor.");
            } else {

                for (RegistroHumor registro : registros) {

                    texto.append("Humor: ")
                            .append(registro.getHumor())
                            .append("\n");

                    texto.append("Data: ")
                            .append(registro.getDataRegistro())
                            .append("\n");

                    texto.append("Descrição: ")
                            .append(registro.getDescricao())
                            .append("\n");

                    texto.append("----------------------------------------")
                            .append("\n\n");
                }
            }

            areaRegistros.setText(texto.toString());
            areaRegistros.setCaretPosition(0);

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Erro ao consultar registros",
                    JOptionPane.ERROR_MESSAGE
            );
        }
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
