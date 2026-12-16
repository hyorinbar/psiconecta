package br.com.ifba.psiconecta.vinculo.view;

import br.com.ifba.psiconecta.app.SessaoUsuario;
import br.com.ifba.psiconecta.vinculo.controller.VinculoIController;
import br.com.ifba.psiconecta.vinculo.entity.Vinculo;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@ Component 

    @Lazy
    public class TelaMeusVinculosPaciente extends JFrame {

        private static final Color AZUL = new Color(38, 108, 159);
        private static final Color TURQUESA = new Color(51, 192, 199);
        private static final Color FUNDO = new Color(240, 250, 250);
        private static final Color BRANCO = Color.WHITE;
        private static final Color CINZA = new Color(100, 120, 130);

        private static final Font TITULO
                = new Font("SansSerif", Font.BOLD, 25);

        private static final Font FONTE
                = new Font("SansSerif", Font.PLAIN, 14);

        private static final Font FONTE_BOTAO
                = new Font("SansSerif", Font.BOLD, 14);

        private final SessaoUsuario sessao;
        private final VinculoIController vinculoController;
        private final ApplicationContext contexto;

        private JTable tabela;
        private DefaultTableModel modelo;
        private JLabel lblMensagem;

        public TelaMeusVinculosPaciente(
                SessaoUsuario sessao,
                VinculoIController vinculoController,
                ApplicationContext contexto) {

            super("PsiConecta - Meus vínculos");

            this.sessao = sessao;
            this.vinculoController = vinculoController;
            this.contexto = contexto;

            montarTela();

            setDefaultCloseOperation(DISPOSE_ON_CLOSE);
            setSize(1070, 629);
            setMinimumSize(new Dimension(900, 580));
            setLocationRelativeTo(null);
        }

        private void montarTela() {

            PainelFundo raiz = new PainelFundo();
            raiz.setLayout(new BorderLayout());

            JPanel cabecalho = new JPanel(new FlowLayout(
                    FlowLayout.LEFT, 35, 15
            ));
            cabecalho.setOpaque(false);

            JLabel nome = new JLabel("PsiConecta");
            nome.setFont(TITULO);
            nome.setForeground(BRANCO);

            cabecalho.add(nome);

            raiz.add(cabecalho, BorderLayout.NORTH);

            JPanel central = new JPanel(new FlowLayout(
                    FlowLayout.CENTER, 20, 5
            ));
            central.setOpaque(false);

            RoundedPanel cartao = new RoundedPanel(25, BRANCO);
            cartao.setLayout(new BorderLayout(15, 15));
            cartao.setBorder(
                    BorderFactory.createEmptyBorder(25, 35, 25, 35)
            );
            cartao.setPreferredSize(new Dimension(900, 490));

            JLabel titulo = new JLabel(
                    "Meus vínculos",
                    SwingConstants.CENTER
            );
            titulo.setFont(TITULO);
            titulo.setForeground(AZUL);

            JLabel descricao = new JLabel(
                    "Acompanhe suas solicitações e profissionais.",
                    SwingConstants.CENTER
            );
            descricao.setFont(FONTE);
            descricao.setForeground(CINZA);

            JPanel painelTitulo = new JPanel();
            painelTitulo.setOpaque(false);
            painelTitulo.setLayout(new javax.swing.BoxLayout(
                    painelTitulo, javax.swing.BoxLayout.Y_AXIS
            ));

            painelTitulo.add(titulo);
            painelTitulo.add(javax.swing.Box.createVerticalStrut(8));
            painelTitulo.add(descricao);

            cartao.add(painelTitulo, BorderLayout.NORTH);

            modelo = new DefaultTableModel(
                    new Object[]{
                        "Psicólogo",
                        "CRP",
                        "Status"
                    }, 0
            ) {
                @Override
                public boolean isCellEditable(int linha, int coluna) {
                    return false;
                }
            };

            tabela = new JTable(modelo);
            tabela.setFont(FONTE);
            tabela.setRowHeight(35);
            tabela.setSelectionBackground(new Color(190, 235, 235));
            tabela.setSelectionForeground(AZUL);
            tabela.setShowVerticalLines(false);

            tabela.getTableHeader().setFont(FONTE_BOTAO);
            tabela.getTableHeader().setBackground(AZUL);
            tabela.getTableHeader().setForeground(BRANCO);

            JScrollPane rolagem = new JScrollPane(tabela);
            rolagem.setBorder(
                    BorderFactory.createLineBorder(
                            new Color(220, 235, 238)
                    )
            );

            cartao.add(rolagem, BorderLayout.CENTER);

            lblMensagem = new JLabel("", SwingConstants.CENTER);
            lblMensagem.setFont(FONTE);
            lblMensagem.setForeground(CINZA);

            JButton btnAtualizar = criarBotao("Atualizar");
            btnAtualizar.addActionListener(e -> carregarVinculos());

            JButton btnVoltar = criarBotao("Voltar ao menu");
            btnVoltar.addActionListener(e -> voltarMenu());

            JPanel painelInferior = new JPanel(
                    new BorderLayout(10, 10)
            );
            painelInferior.setOpaque(false);

            painelInferior.add(lblMensagem, BorderLayout.NORTH);

            JPanel botoes = new JPanel(new FlowLayout(
                    FlowLayout.CENTER, 15, 0
            ));
            botoes.setOpaque(false);

            botoes.add(btnAtualizar);
            botoes.add(btnVoltar);

            painelInferior.add(botoes, BorderLayout.SOUTH);

            cartao.add(painelInferior, BorderLayout.SOUTH);

            central.add(cartao);
            raiz.add(central, BorderLayout.CENTER);

            setContentPane(raiz);
        }

        private void carregarVinculos() {

            try {

                modelo.setRowCount(0);

                if (sessao.getPaciente() == null) {
                    lblMensagem.setText(
                            "Perfil de paciente não encontrado."
                    );
                    return;
                }

                List<Vinculo> vinculos
                        = vinculoController.listarDoPaciente(
                                sessao.getPaciente()
                        );

                for (Vinculo vinculo : vinculos) {

                    String nomePsicologo
                            = vinculo.getPsicologo()
                                    .getUsuario()
                                    .getNome();

                    String crp
                            = vinculo.getPsicologo().getCrp();

                    String status
                            = formatarStatus(vinculo);

                    modelo.addRow(new Object[]{
                        nomePsicologo,
                        crp,
                        status
                    });
                }

                if (vinculos.isEmpty()) {

                    lblMensagem.setText(
                            "Você ainda não possui solicitações de vínculo."
                    );

                } else {

                    lblMensagem.setText(
                            vinculos.size() + " vínculo(s) encontrado(s)."
                    );
                }

            } catch (Exception e) {

                JOptionPane.showMessageDialog(
                        this,
                        "Não foi possível carregar seus vínculos: "
                        + e.getMessage(),
                        "Erro",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }

        private String formatarStatus(Vinculo vinculo) {

            switch (vinculo.getStatus()) {

                case PENDENTE:
                    return "Pendente";

                case ATIVO:
                    return "Ativo";

                case RECUSADO:
                    return "Recusado";

                case ENCERRADO:
                    return "Encerrado";

                default:
                    return vinculo.getStatus().toString();
            }
        }

        private JButton criarBotao(String texto) {

            JButton botao = new JButton(texto);

            botao.setFont(FONTE_BOTAO);
            botao.setForeground(BRANCO);
            botao.setBackground(TURQUESA);
            botao.setFocusPainted(false);
            botao.setBorderPainted(false);
            botao.setOpaque(true);
            botao.setCursor(new Cursor(Cursor.HAND_CURSOR));

            return botao;
        }

        private void voltarMenu() {

            contexto.getBean(
                    br.com.ifba.psiconecta.usuario.view.TelaMenuPaciente.class
            ).setVisible(true);

            dispose();
        }

        @Override
        public void setVisible(boolean visivel) {

            if (visivel) {
                carregarVinculos();
            }

            super.setVisible(visivel);
        }

        private static class RoundedPanel extends JPanel {

            private final int raio;
            private final Color cor;

            public RoundedPanel(int raio, Color cor) {
                this.raio = raio;
                this.cor = cor;
                setOpaque(false);
            }

            @Override
            protected void paintComponent(Graphics g) {

                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setColor(cor);
                g2.fillRoundRect(
                        0, 0,
                        getWidth(), getHeight(),
                        raio, raio
                );

                g2.dispose();

                super.paintComponent(g);
            }
        }

        private class PainelFundo extends JPanel {

            private final java.awt.Image imagem;

            public PainelFundo() {

                java.net.URL caminho
                        = getClass().getResource("/images/BG.png");

                if (caminho != null) {
                    imagem = new javax.swing.ImageIcon(caminho).getImage();
                } else {
                    imagem = null;
                }
            }

            @Override
            protected void paintComponent(Graphics g) {

                super.paintComponent(g);

                if (imagem != null) {

                    g.drawImage(
                            imagem,
                            0, 0,
                            getWidth(), getHeight(),
                            this
                    );

                } else {

                    g.setColor(FUNDO);
                    g.fillRect(0, 0, getWidth(), getHeight());
                }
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
            .addGap(0, 880, Short.MAX_VALUE)
        );
        panelLayout.setVerticalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 450, Short.MAX_VALUE)
        );

        getContentPane().add(panel, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 70, 880, 450));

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
