package br.com.ifba.psiconecta.vinculo.view;

import br.com.ifba.psiconecta.app.SessaoUsuario;
import br.com.ifba.psiconecta.infrastructure.exception.NegocioException;
import br.com.ifba.psiconecta.usuario.controller.PerfilIController;
import br.com.ifba.psiconecta.usuario.view.TelaLogin;
import br.com.ifba.psiconecta.usuario.view.TelaMenuPaciente;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component 
@Lazy
    public class TelaVinculosPsicologo extends JFrame {

        private final SessaoUsuario sessao;
        private final PerfilIController perfilController;
        private final ApplicationContext contexto;

        private JLabel lblBoasVindas;

        private JButton btnCriarPaciente;
        private JButton btnTrocar;
        private JButton btnSair;

        private JPanel painelPrincipal;

        private final Color AZUL = new Color(38, 108, 159);
        private final Color TURQUESA = new Color(51, 192, 199);
        private final Color AZUL_CLARO = new Color(225, 243, 250);
        private final Color BRANCO = Color.WHITE;

        public TelaVinculosPsicologo(
                SessaoUsuario sessao,
                PerfilIController perfilController,
                ApplicationContext contexto) {

            super("PsiConecta - Área do Psicólogo");

            this.sessao = sessao;
            this.perfilController = perfilController;
            this.contexto = contexto;

            configurarJanela();
            construirTela();
            configurarEventos();
        }

        private void configurarJanela() {
            setDefaultCloseOperation(EXIT_ON_CLOSE);
            setSize(1070, 629);
            setLocationRelativeTo(null);
            setResizable(false);
        }

        private void construirTela() {

            JPanel raiz = new JPanel(new GridBagLayout()) {
                private Image fundo;

                {
                    try {
                        fundo = new ImageIcon(
                                getClass().getResource("/images/BG.png")
                        ).getImage();
                    } catch (Exception e) {
                        fundo = null;
                    }
                }

                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);

                    if (fundo != null) {
                        g.drawImage(fundo, 0, 0,
                                getWidth(), getHeight(), this);
                    } else {
                        g.setColor(AZUL_CLARO);
                        g.fillRect(0, 0, getWidth(), getHeight());
                    }
                }
            };

            painelPrincipal = new JPanel(new BorderLayout(20, 20));
            painelPrincipal.setBackground(new Color(255, 255, 255, 238));
            painelPrincipal.setBorder(
                    new EmptyBorder(30, 45, 25, 45)
            );
            painelPrincipal.setPreferredSize(new Dimension(850, 510));

            criarCabecalho();
            criarConteudo();
            criarRodape();

            raiz.add(painelPrincipal);
            setContentPane(raiz);
        }

        private void criarCabecalho() {

            JPanel cabecalho = new JPanel(new BorderLayout());
            cabecalho.setOpaque(false);

            JLabel lblLogo = new JLabel("PsiConecta");
            lblLogo.setFont(new Font("SansSerif", Font.BOLD, 30));
            lblLogo.setForeground(AZUL);

            JLabel lblTipo = new JLabel("ÁREA DO PSICÓLOGO");
            lblTipo.setFont(new Font("SansSerif", Font.BOLD, 12));
            lblTipo.setForeground(TURQUESA);

            JPanel identificacao = new JPanel();
            identificacao.setOpaque(false);
            identificacao.setLayout(new BoxLayout(
                    identificacao, BoxLayout.Y_AXIS
            ));

            lblLogo.setAlignmentX(JComponent.LEFT_ALIGNMENT);
            lblTipo.setAlignmentX(JComponent.LEFT_ALIGNMENT);

            identificacao.add(lblLogo);
            identificacao.add(Box.createVerticalStrut(5));
            identificacao.add(lblTipo);

            cabecalho.add(identificacao, BorderLayout.WEST);

            painelPrincipal.add(cabecalho, BorderLayout.NORTH);
        }

        private void criarConteudo() {

            JPanel conteudo = new JPanel();
            conteudo.setOpaque(false);
            conteudo.setLayout(new BoxLayout(
                    conteudo, BoxLayout.Y_AXIS
            ));

            lblBoasVindas = new JLabel("Olá, Psicólogo!");
            lblBoasVindas.setFont(
                    new Font("SansSerif", Font.BOLD, 25)
            );
            lblBoasVindas.setForeground(AZUL);
            lblBoasVindas.setAlignmentX(JComponent.LEFT_ALIGNMENT);

            JLabel subtitulo = new JLabel(
                    "Gerencie seus atendimentos e acompanhe seus pacientes."
            );
            subtitulo.setFont(new Font("SansSerif", Font.PLAIN, 14));
            subtitulo.setForeground(new Color(90, 110, 125));
            subtitulo.setAlignmentX(JComponent.LEFT_ALIGNMENT);

            conteudo.add(lblBoasVindas);
            conteudo.add(Box.createVerticalStrut(8));
            conteudo.add(subtitulo);
            conteudo.add(Box.createVerticalStrut(35));

            JPanel grade = new JPanel(new GridLayout(2, 2, 18, 18));
            grade.setOpaque(false);
            grade.setMaximumSize(new Dimension(760, 220));
            grade.setAlignmentX(JComponent.LEFT_ALIGNMENT);

            grade.add(criarCartao(
                    "Meus vínculos",
                    "Visualize seus pacientes vinculados."
            ));

            grade.add(criarCartao(
                    "Agenda",
                    "Organize seus atendimentos."
            ));

            grade.add(criarCartao(
                    "Evolução dos pacientes",
                    "Acompanhe os registros emocionais."
            ));

            grade.add(criarCartao(
                    "Meu perfil",
                    "Consulte suas informações profissionais."
            ));

            conteudo.add(grade);

            painelPrincipal.add(conteudo, BorderLayout.CENTER);
        }

        private JPanel criarCartao(String titulo, String descricao) {

            JPanel cartao = new JPanel();
            cartao.setLayout(new BoxLayout(
                    cartao, BoxLayout.Y_AXIS
            ));

            cartao.setBackground(BRANCO);
            cartao.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(
                            new Color(210, 230, 240), 1
                    ),
                    new EmptyBorder(18, 20, 18, 20)
            ));

            JLabel lblTitulo = new JLabel(titulo);
            lblTitulo.setFont(
                    new Font("SansSerif", Font.BOLD, 16)
            );
            lblTitulo.setForeground(AZUL);

            JLabel lblDescricao = new JLabel(
                    "<html><div style='width:260px'>"
                    + descricao + "</div></html>"
            );
            lblDescricao.setFont(
                    new Font("SansSerif", Font.PLAIN, 12)
            );
            lblDescricao.setForeground(new Color(100, 115, 125));

            cartao.add(lblTitulo);
            cartao.add(Box.createVerticalStrut(10));
            cartao.add(lblDescricao);

            return cartao;
        }

        private void criarRodape() {

            JPanel rodape = new JPanel(
                    new FlowLayout(FlowLayout.RIGHT, 12, 0)
            );
            rodape.setOpaque(false);

            btnCriarPaciente = criarBotao(
                    "Criar perfil de paciente", TURQUESA, BRANCO
            );

            btnTrocar = criarBotao(
                    "Trocar para paciente", AZUL, BRANCO
            );

            btnSair = criarBotao(
                    "Sair", new Color(235, 240, 243), AZUL
            );

            rodape.add(btnCriarPaciente);
            rodape.add(btnTrocar);
            rodape.add(btnSair);

            painelPrincipal.add(rodape, BorderLayout.SOUTH);
        }

        private JButton criarBotao(
                String texto, Color fundo, Color textoCor) {

            JButton botao = new JButton(texto);

            botao.setFont(
                    new Font("SansSerif", Font.BOLD, 12)
            );
            botao.setForeground(textoCor);
            botao.setBackground(fundo);
            botao.setFocusPainted(false);
            botao.setBorderPainted(false);
            botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
            botao.setBorder(
                    new EmptyBorder(12, 18, 12, 18)
            );

            return botao;
        }

        private void configurarEventos() {

            btnCriarPaciente.addActionListener(
                    e -> criarPerfilPaciente()
            );

            btnTrocar.addActionListener(e -> {
                contexto.getBean(TelaMenuPaciente.class)
                        .setVisible(true);
                dispose();
            });

            btnSair.addActionListener(e -> {
                sessao.limpar();
                contexto.getBean(TelaLogin.class)
                        .setVisible(true);
                dispose();
            });
        }

        @Override
        public void setVisible(boolean visivel) {
            if (visivel) {
                atualizar();
            }
            super.setVisible(visivel);
        }

        private void atualizar() {

            if (sessao.getUsuario() != null) {
                lblBoasVindas.setText(
                        "Olá, " + sessao.getUsuario().getNome() + "!"
                );
            }

            btnCriarPaciente.setVisible(
                    sessao.getPaciente() == null
            );

            btnTrocar.setVisible(
                    sessao.getPaciente() != null
            );
        }

        private void criarPerfilPaciente() {

            try {
                perfilController.adicionarPerfilPaciente(
                        sessao.getUsuario()
                );

                sessao.setPaciente(
                        perfilController.buscarPaciente(
                                sessao.getUsuario()
                        )
                );

                JOptionPane.showMessageDialog(
                        this,
                        "Perfil de paciente criado com sucesso!"
                );

                atualizar();

            } catch (NegocioException e) {

                JOptionPane.showMessageDialog(
                        this,
                        e.getMessage(),
                        "Atenção",
                        JOptionPane.WARNING_MESSAGE
                );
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
