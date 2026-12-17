package br.com.ifba.psiconecta.usuario.view;

import br.com.ifba.psiconecta.app.SessaoUsuario;
import br.com.ifba.psiconecta.infrastructure.exception.NegocioException;
import br.com.ifba.psiconecta.registrohumor.view.TelaMeusRegistros;
import br.com.ifba.psiconecta.registrohumor.view.TelaRegistroHumor;
import br.com.ifba.psiconecta.usuario.controller.PerfilIController;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.FlowLayout;
import java.awt.RenderingHints;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.Box;
import javax.swing.BoxLayout;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@ Component 

    @Lazy
    public class TelaMenuPaciente extends JFrame {

        private static final Color AZUL = new Color(38, 108, 159);
        private static final Color TURQUESA = new Color(51, 192, 199);
        private static final Color FUNDO = new Color(240, 250, 250);
        private static final Color BRANCO = Color.WHITE;
        private static final Color CINZA = new Color(100, 120, 130);

        private static final Font TITULO
                = new Font("SansSerif", Font.BOLD, 25);

        private static final Font SUBTITULO
                = new Font("SansSerif", Font.PLAIN, 14);

        private static final Font FONTE_BOTAO
                = new Font("SansSerif", Font.BOLD, 14);

        private final SessaoUsuario sessao;
        private final PerfilIController perfilController;
        private final ApplicationContext contexto;

        private JLabel lblBoasVindas;

        private JButton btnCriarPsicologo;
        private JButton btnTrocar;
        private JButton btnSair;

        public TelaMenuPaciente(
                SessaoUsuario sessao,
                PerfilIController perfilController,
                ApplicationContext contexto) {

            super("PsiConecta - Paciente");

            this.sessao = sessao;
            this.perfilController = perfilController;
            this.contexto = contexto;

            montarTela();

            setDefaultCloseOperation(EXIT_ON_CLOSE);
            setSize(1200, 700);
            setMinimumSize(new Dimension(1100, 650));
            setLocationRelativeTo(null);
            setResizable(true);
        }

        private void montarTela() {

            PainelFundo raiz = new PainelFundo();

            raiz.setLayout(new BorderLayout());

            raiz.add(criarCabecalho(), BorderLayout.NORTH);
            raiz.add(criarConteudo(), BorderLayout.CENTER);

            setContentPane(raiz);
        }

        private JPanel criarCabecalho() {

            JPanel cabecalho = new JPanel(new BorderLayout());

            cabecalho.setOpaque(false);

            cabecalho.setBorder(
                    BorderFactory.createEmptyBorder(15, 35, 10, 35)
            );

            JPanel identidade = new JPanel(
                    new FlowLayout(FlowLayout.LEFT, 10, 0)
            );

            identidade.setOpaque(false);

            JLabel logo = new JLabel();

            java.net.URL caminhoLogo
                    = getClass().getResource("/images/logo1.png");

            if (caminhoLogo != null) {

                ImageIcon imagem = new ImageIcon(caminhoLogo);

                Image redimensionada = imagem.getImage()
                        .getScaledInstance(
                                55,
                                55,
                                Image.SCALE_SMOOTH
                        );

                logo.setIcon(new ImageIcon(redimensionada));
            }

            JPanel textos = new JPanel();

            textos.setOpaque(false);

            textos.setLayout(
                    new BoxLayout(textos, BoxLayout.Y_AXIS)
            );

            JLabel nome = new JLabel("PsiConecta");

            nome.setFont(TITULO);
            nome.setForeground(BRANCO);

            textos.add(nome);

            identidade.add(logo);
            identidade.add(textos);

            cabecalho.add(identidade, BorderLayout.WEST);

            return cabecalho;
        }

        private JPanel criarConteudo() {

            JPanel central = new JPanel(
                    new FlowLayout(
                            FlowLayout.CENTER,
                            20,
                            5
                    )
            );

            central.setOpaque(false);

            RoundedPanel cartao = new RoundedPanel(25, BRANCO);

            cartao.setLayout(
                    new BoxLayout(cartao, BoxLayout.Y_AXIS)
            );

            cartao.setBorder(
                    BorderFactory.createEmptyBorder(
                            25,
                            35,
                            25,
                            35
                    )
            );

            cartao.setPreferredSize(
                    new Dimension(850, 510)
            );

            lblBoasVindas = new JLabel(
                    "",
                    SwingConstants.CENTER
            );

            lblBoasVindas.setFont(TITULO);
            lblBoasVindas.setForeground(AZUL);
            lblBoasVindas.setAlignmentX(CENTER_ALIGNMENT);

            JLabel mensagem = new JLabel(
                    "Que bom ter você por aqui! Cuide de você no seu tempo."
            );

            mensagem.setFont(SUBTITULO);
            mensagem.setForeground(CINZA);
            mensagem.setAlignmentX(CENTER_ALIGNMENT);

            cartao.add(lblBoasVindas);
            cartao.add(Box.createVerticalStrut(8));
            cartao.add(mensagem);

            cartao.add(Box.createVerticalStrut(25));

            JLabel tituloFuncoes = new JLabel(
                    "O que você deseja fazer?"
            );

            tituloFuncoes.setFont(
                    new Font("SansSerif", Font.BOLD, 17)
            );

            tituloFuncoes.setForeground(AZUL);
            tituloFuncoes.setAlignmentX(CENTER_ALIGNMENT);

            cartao.add(tituloFuncoes);
            cartao.add(Box.createVerticalStrut(15));

            JPanel funcionalidades = new JPanel(
                    new GridLayout(2, 2, 20, 18)
            );

            funcionalidades.setOpaque(false);

            funcionalidades.setMaximumSize(
                    new Dimension(780, 230)
            );

            funcionalidades.setAlignmentX(CENTER_ALIGNMENT);

            funcionalidades.add(
                    criarCartao(
                            "Buscar psicólogos",
                            "Encontre profissionais para você.",
                            () -> {

                                contexto.getBean(
                                        br.com.ifba.psiconecta.vinculo.view.TelaBuscarPsicologos.class
                                ).setVisible(true);

                                dispose();
                            }
                    )
            );

            funcionalidades.add(
                    criarCartao(
                            "Meus vínculos",
                            "Acompanhe seus profissionais.",
                            () -> {

                                contexto.getBean(
                                        br.com.ifba.psiconecta.vinculo.view.TelaMeusVinculosPaciente.class
                                ).setVisible(true);

                                dispose();
                            }
                    )
            );

            funcionalidades.add(
                    criarCartao(
                            "Registrar humor",
                            "Registre como foi seu dia.",
                            () -> {

                                TelaRegistroHumor tela
                                = contexto.getBean(TelaRegistroHumor.class);

                                tela.setLocationRelativeTo(null);
                                tela.setVisible(true);

                                dispose();
                            }
                    )
            );

            funcionalidades.add(
                    criarCartao(
                            "Meus registros",
                            "Consulte seu histórico privado.",
                            () -> {
                                TelaMeusRegistros tela =
                                        contexto.getBean(TelaMeusRegistros.class);

                                tela.setLocationRelativeTo(null);
                                tela.setVisible(true);
                                dispose();
                            }
                    )
            );

            cartao.add(funcionalidades);

            cartao.add(Box.createVerticalStrut(20));

            JPanel painelPerfil = new JPanel(
                    new GridLayout(1, 2, 10, 0)
            );

            painelPerfil.setOpaque(false);

            painelPerfil.setMaximumSize(
                    new Dimension(780, 42)
            );

            btnCriarPsicologo = criarBotao(
                    "Criar perfil de psicólogo (CRP)"
            );

            btnCriarPsicologo.addActionListener(
                    e -> criarPerfilPsicologo()
            );

            btnTrocar = criarBotao(
                    "Acessar perfil de psicólogo"
            );

            btnTrocar.addActionListener(e -> {

                contexto.getBean(
                        TelaMenuPsicologo.class
                ).setVisible(true);

                dispose();
            });

            painelPerfil.add(btnCriarPsicologo);
            painelPerfil.add(btnTrocar);

            cartao.add(painelPerfil);

            cartao.add(Box.createVerticalStrut(10));

            btnSair = new JButton("Sair da conta");

            btnSair.setFont(SUBTITULO);
            btnSair.setForeground(AZUL);
            btnSair.setBackground(BRANCO);
            btnSair.setBorderPainted(false);
            btnSair.setFocusPainted(false);
            btnSair.setContentAreaFilled(false);
            btnSair.setAlignmentX(CENTER_ALIGNMENT);

            btnSair.setCursor(
                    new java.awt.Cursor(
                            java.awt.Cursor.HAND_CURSOR
                    )
            );

            btnSair.addActionListener(e -> {

                sessao.limpar();

                contexto.getBean(
                        TelaLogin.class
                ).setVisible(true);

                dispose();
            });

            JButton btnConta = new JButton("Minha conta");

            btnConta.setFont(SUBTITULO);
            btnConta.setForeground(AZUL);
            btnConta.setBorderPainted(false);
            btnConta.setFocusPainted(false);
            btnConta.setContentAreaFilled(false);
            btnConta.setAlignmentX(CENTER_ALIGNMENT);

            btnConta.setCursor(
                    new java.awt.Cursor(
                            java.awt.Cursor.HAND_CURSOR
                    )
            );

            btnConta.addActionListener(e -> {

                contexto.getBean(
                        TelaMinhaConta3.class
                ).abrir(TelaMenuPaciente.class);

                dispose();
            });

            cartao.add(btnConta);
            cartao.add(btnSair);

            central.add(cartao);

            return central;
        }

        private JPanel criarCartao(
                String titulo,
                String descricao) {

            return criarCartao(titulo, descricao, null);
        }

        private JPanel criarCartao(
                String titulo,
                String descricao,
                Runnable acao) {

            RoundedPanel cartao = new RoundedPanel(18, FUNDO);

            cartao.setLayout(
                    new BorderLayout(12, 5)
            );

            cartao.setBorder(
                    BorderFactory.createEmptyBorder(
                            15,
                            18,
                            15,
                            18
                    )
            );

            JPanel painelTexto = new JPanel();

            painelTexto.setOpaque(false);

            painelTexto.setLayout(
                    new BoxLayout(
                            painelTexto,
                            BoxLayout.Y_AXIS
                    )
            );

            JLabel nome = new JLabel(titulo);

            nome.setFont(FONTE_BOTAO);
            nome.setForeground(AZUL);

            JLabel texto = new JLabel(
                    "<html><body style='width:190px'>"
                    + descricao
                    + "</body></html>"
            );

            texto.setFont(SUBTITULO);
            texto.setForeground(CINZA);

            painelTexto.add(nome);
            painelTexto.add(Box.createVerticalStrut(8));
            painelTexto.add(texto);

            JButton btnAcessar = new JButton(
                    acao == null ? "Em breve" : "Acessar"
            );

            btnAcessar.setFont(
                    new Font("SansSerif", Font.BOLD, 11)
            );

            btnAcessar.setForeground(BRANCO);

            btnAcessar.setBackground(
                    acao == null
                            ? new Color(190, 205, 210)
                            : TURQUESA
            );

            btnAcessar.setFocusPainted(false);
            btnAcessar.setBorderPainted(false);
            btnAcessar.setOpaque(true);

            btnAcessar.setPreferredSize(
                    new Dimension(90, 30)
            );

            btnAcessar.setMinimumSize(
                    new Dimension(90, 30)
            );

            btnAcessar.setMaximumSize(
                    new Dimension(90, 30)
            );

            btnAcessar.setEnabled(acao != null);

            if (acao != null) {

                btnAcessar.setCursor(
                        new java.awt.Cursor(
                                java.awt.Cursor.HAND_CURSOR
                        )
                );

                btnAcessar.addActionListener(
                        e -> acao.run()
                );
            }

            cartao.add(
                    painelTexto,
                    BorderLayout.CENTER
            );

            cartao.add(
                    btnAcessar,
                    BorderLayout.EAST
            );

            return cartao;
        }

        private JButton criarBotao(String texto) {

            JButton botao = new JButton(texto);

            botao.setFont(FONTE_BOTAO);
            botao.setForeground(BRANCO);
            botao.setBackground(TURQUESA);

            botao.setFocusPainted(false);
            botao.setBorderPainted(false);
            botao.setOpaque(true);

            botao.setCursor(
                    new java.awt.Cursor(
                            java.awt.Cursor.HAND_CURSOR
                    )
            );

            return botao;
        }

        @Override
        public void setVisible(boolean visivel) {

            if (visivel && lblBoasVindas != null) {
                atualizar();
            }

            super.setVisible(visivel);
        }

        private void atualizar() {

            lblBoasVindas.setText(
                    "Olá, " + sessao.getUsuario().getNome() + "!"
            );

            btnCriarPsicologo.setVisible(
                    sessao.getPsicologo() == null
            );

            btnTrocar.setVisible(
                    sessao.getPsicologo() != null
            );
        }

        private void criarPerfilPsicologo() {

            try {

                String crp = JOptionPane.showInputDialog(
                        this,
                        "Informe seu CRP (formato 00/00000):",
                        "Perfil de psicólogo",
                        JOptionPane.QUESTION_MESSAGE
                );

                if (crp == null) {
                    return;
                }

                perfilController.adicionarPerfilPsicologo(
                        sessao.getUsuario(),
                        crp
                );

                sessao.setPsicologo(
                        perfilController.buscarPsicologo(
                                sessao.getUsuario()
                        )
                );

                JOptionPane.showMessageDialog(
                        this,
                        "Perfil de psicólogo criado!"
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
                        0,
                        0,
                        getWidth(),
                        getHeight(),
                        raio,
                        raio
                );

                g2.dispose();

                super.paintComponent(g);
            }
        }

        private class PainelFundo extends JPanel {

            private final Image imagem;

            public PainelFundo() {

                java.net.URL caminho
                        = getClass().getResource("/images/BG.png");

                if (caminho != null) {
                    imagem = new ImageIcon(caminho).getImage();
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
                            0,
                            0,
                            getWidth(),
                            getHeight(),
                            this
                    );

                } else {

                    g.setColor(FUNDO);

                    g.fillRect(
                            0,
                            0,
                            getWidth(),
                            getHeight()
                    );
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
            .addGap(0, 790, Short.MAX_VALUE)
        );
        panelLayout.setVerticalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 450, Short.MAX_VALUE)
        );

        getContentPane().add(panel, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 80, 790, 450));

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
