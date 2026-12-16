
package br.com.ifba.psiconecta.usuario.view;

import br.com.ifba.psiconecta.app.SessaoUsuario;
import br.com.ifba.psiconecta.infrastructure.exception.NegocioException;
import br.com.ifba.psiconecta.usuario.controller.PerfilIController;
import br.com.ifba.psiconecta.vinculo.view.TelaVinculosPsicologo;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class TelaMenuPsicologo extends JFrame {

    private static final Color AZUL = new Color(38, 108, 159);
    private static final Color TURQUESA = new Color(51, 192, 199);
    private static final Color AZUL_CLARO = new Color(225, 243, 250);
    private static final Color BRANCO = Color.WHITE;
    private static final Color CINZA = new Color(100, 115, 125);

    private final SessaoUsuario sessao;
    private final PerfilIController perfilController;
    private final ApplicationContext contexto;

    private JLabel lblBoasVindas;

    private JButton btnCriarPaciente;
    private JButton btnTrocar;
    private JButton btnSair;

    public TelaMenuPsicologo(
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
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1070, 629);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void construirTela() {

        JPanel raiz = new JPanel(new java.awt.GridBagLayout()) {

            private final Image fundo = carregarFundo();

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                if (fundo != null) {
                    g.drawImage(
                            fundo,
                            0,
                            0,
                            getWidth(),
                            getHeight(),
                            this
                    );
                } else {
                    g.setColor(AZUL_CLARO);
                    g.fillRect(0, 0, getWidth(), getHeight());
                }
            }

            private Image carregarFundo() {
                java.net.URL recurso =
                        getClass().getResource("/images/BG.png");

                return recurso == null
                        ? null
                        : new ImageIcon(recurso).getImage();
            }
        };

        JPanel painelPrincipal = new JPanel(
                new BorderLayout(20, 20)
        );

        painelPrincipal.setBackground(
                new Color(255, 255, 255, 238)
        );

        painelPrincipal.setBorder(
                new EmptyBorder(30, 45, 25, 45)
        );

        painelPrincipal.setPreferredSize(
                new Dimension(850, 510)
        );

        painelPrincipal.add(
                criarCabecalho(),
                BorderLayout.NORTH
        );

        painelPrincipal.add(
                criarConteudo(),
                BorderLayout.CENTER
        );

        painelPrincipal.add(
                criarRodape(),
                BorderLayout.SOUTH
        );

        raiz.add(painelPrincipal);

        setContentPane(raiz);
    }

    private JPanel criarCabecalho() {

        JPanel cabecalho = new JPanel(new BorderLayout());
        cabecalho.setOpaque(false);

        JPanel identificacao = new JPanel();

        identificacao.setOpaque(false);

        identificacao.setLayout(
                new BoxLayout(
                        identificacao,
                        BoxLayout.Y_AXIS
                )
        );

        JLabel lblLogo = new JLabel("PsiConecta");

        lblLogo.setFont(
                new Font("SansSerif", Font.BOLD, 30)
        );

        lblLogo.setForeground(AZUL);

        JLabel lblTipo = new JLabel("ÁREA DO PSICÓLOGO");

        lblTipo.setFont(
                new Font("SansSerif", Font.BOLD, 12)
        );

        lblTipo.setForeground(TURQUESA);

        lblLogo.setAlignmentX(JComponent.LEFT_ALIGNMENT);
        lblTipo.setAlignmentX(JComponent.LEFT_ALIGNMENT);

        identificacao.add(lblLogo);
        identificacao.add(Box.createVerticalStrut(5));
        identificacao.add(lblTipo);

        cabecalho.add(
                identificacao,
                BorderLayout.WEST
        );

        return cabecalho;
    }

    private JPanel criarConteudo() {

        JPanel conteudo = new JPanel();

        conteudo.setOpaque(false);

        conteudo.setLayout(
                new BoxLayout(
                        conteudo,
                        BoxLayout.Y_AXIS
                )
        );

        lblBoasVindas = new JLabel("Olá, Psicólogo!");

        lblBoasVindas.setFont(
                new Font("SansSerif", Font.BOLD, 25)
        );

        lblBoasVindas.setForeground(AZUL);

        lblBoasVindas.setAlignmentX(
                JComponent.LEFT_ALIGNMENT
        );

        JLabel subtitulo = new JLabel(
                "Gerencie seus atendimentos e acompanhe seus pacientes."
        );

        subtitulo.setFont(
                new Font("SansSerif", Font.PLAIN, 14)
        );

        subtitulo.setForeground(
                new Color(90, 110, 125)
        );

        subtitulo.setAlignmentX(
                JComponent.LEFT_ALIGNMENT
        );

        conteudo.add(lblBoasVindas);
        conteudo.add(Box.createVerticalStrut(8));
        conteudo.add(subtitulo);
        conteudo.add(Box.createVerticalStrut(35));

        JPanel grade = new JPanel(
                new GridLayout(2, 2, 18, 18)
        );

        grade.setOpaque(false);

        grade.setMaximumSize(
                new Dimension(760, 220)
        );

        grade.setAlignmentX(
                JComponent.LEFT_ALIGNMENT
        );

        grade.add(
                criarCartao(
                        "Meus vínculos",
                        "Visualize solicitações e pacientes vinculados.",
                        this::abrirVinculos
                )
        );

        grade.add(
                criarCartao(
                        "Agenda",
                        "Organize seus atendimentos.",
                        () -> mostrarEmDesenvolvimento("Agenda")
                )
        );

        grade.add(
                criarCartao(
                        "Evolução dos pacientes",
                        "Acompanhe os registros emocionais.",
                        () -> mostrarEmDesenvolvimento(
                                "Evolução dos pacientes"
                        )
                )
        );

        grade.add(
                criarCartao(
                        "Meu perfil",
                        "Consulte suas informações profissionais.",
                        this::mostrarMeuPerfil
                )
        );

        conteudo.add(grade);

        return conteudo;
    }

    private JPanel criarCartao(
            String titulo,
            String descricao,
            Runnable acao) {

        JPanel cartao = new JPanel();

        cartao.setLayout(
                new BoxLayout(
                        cartao,
                        BoxLayout.Y_AXIS
                )
        );

        cartao.setBackground(BRANCO);

        cartao.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(210, 230, 240),
                                1
                        ),
                        new EmptyBorder(18, 20, 18, 20)
                )
        );

        cartao.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        cartao.setToolTipText(
                "Clique para abrir: " + titulo
        );

        JLabel lblTitulo = new JLabel(titulo);

        lblTitulo.setFont(
                new Font("SansSerif", Font.BOLD, 16)
        );

        lblTitulo.setForeground(AZUL);

        JLabel lblDescricao = new JLabel(
                "<html><div style='width:260px'>"
                + descricao
                + "</div></html>"
        );

        lblDescricao.setFont(
                new Font("SansSerif", Font.PLAIN, 12)
        );

        lblDescricao.setForeground(CINZA);

        cartao.add(lblTitulo);
        cartao.add(Box.createVerticalStrut(10));
        cartao.add(lblDescricao);

        MouseAdapter eventoClique = new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                if (e.getButton() == MouseEvent.BUTTON1) {
                    acao.run();
                }
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                cartao.setBorder(
                        BorderFactory.createCompoundBorder(
                                BorderFactory.createLineBorder(
                                        TURQUESA,
                                        2
                                ),
                                new EmptyBorder(17, 19, 17, 19)
                        )
                );
            }

            @Override
            public void mouseExited(MouseEvent e) {
                cartao.setBorder(
                        BorderFactory.createCompoundBorder(
                                BorderFactory.createLineBorder(
                                        new Color(210, 230, 240),
                                        1
                                ),
                                new EmptyBorder(18, 20, 18, 20)
                        )
                );
            }
        };

        // O evento é aplicado ao cartão e aos componentes internos.
        adicionarEventoClique(cartao, eventoClique);

        return cartao;
    }

    private void adicionarEventoClique(
            java.awt.Container container,
            MouseAdapter evento) {

        container.addMouseListener(evento);

        for (java.awt.Component componente
                : container.getComponents()) {

            componente.addMouseListener(evento);

            if (componente instanceof java.awt.Container) {
                adicionarEventoClique(
                        (java.awt.Container) componente,
                        evento
                );
            }
        }
    }

    private JPanel criarRodape() {

        JPanel rodape = new JPanel(
                new FlowLayout(
                        FlowLayout.RIGHT,
                        12,
                        0
                )
        );

        rodape.setOpaque(false);

        btnCriarPaciente = criarBotao(
                "Criar perfil de paciente",
                TURQUESA,
                BRANCO
        );

        btnTrocar = criarBotao(
                "Trocar para paciente",
                AZUL,
                BRANCO
        );

        btnSair = criarBotao(
                "Sair",
                new Color(235, 240, 243),
                AZUL
        );

        rodape.add(btnCriarPaciente);
        rodape.add(btnTrocar);
        rodape.add(btnSair);

        return rodape;
    }

    private JButton criarBotao(
            String texto,
            Color fundo,
            Color textoCor) {

        JButton botao = new JButton(texto);

        botao.setFont(
                new Font("SansSerif", Font.BOLD, 12)
        );

        botao.setForeground(textoCor);
        botao.setBackground(fundo);
        botao.setFocusPainted(false);
        botao.setBorderPainted(false);

        botao.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        botao.setBorder(
                new EmptyBorder(12, 18, 12, 18)
        );

        botao.setOpaque(true);
        botao.setEnabled(true);

        return botao;
    }

    private void configurarEventos() {

        btnCriarPaciente.addActionListener(
                e -> criarPerfilPaciente()
        );

        btnTrocar.addActionListener(e -> {

            contexto.getBean(
                    TelaMenuPaciente.class
            ).setVisible(true);

            dispose();
        });

        btnSair.addActionListener(e -> {

            int resposta = JOptionPane.showConfirmDialog(
                    this,
                    "Deseja realmente sair da sua conta?",
                    "Confirmar saída",
                    JOptionPane.YES_NO_OPTION
            );

            if (resposta == JOptionPane.YES_OPTION) {

                sessao.limpar();

                contexto.getBean(
                        TelaLogin.class
                ).setVisible(true);

                dispose();
            }
        });
    }

    private void abrirVinculos() {

        if (sessao.getPsicologo() == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Não foi encontrado um perfil de psicólogo nesta sessão.",
                    "Atenção",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        contexto.getBean(
                TelaVinculosPsicologo.class
        ).setVisible(true);

        dispose();
    }

    private void mostrarEmDesenvolvimento(
            String funcionalidade) {

        JOptionPane.showMessageDialog(
                this,
                "A funcionalidade '" + funcionalidade
                + "' ainda está em desenvolvimento.",
                "Em desenvolvimento",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void mostrarMeuPerfil() {

        if (sessao.getPsicologo() == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Não foi encontrado um perfil de psicólogo nesta sessão.",
                    "Atenção",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        String nome = sessao.getUsuario() == null
                ? "Não informado"
                : sessao.getUsuario().getNome();

        String crp = sessao.getPsicologo().getCrp();

        JOptionPane.showMessageDialog(
                this,
                "Nome: " + nome + "\nCRP: " + crp,
                "Meu perfil",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    @Override
    public void setVisible(boolean visivel) {

        if (visivel && lblBoasVindas != null) {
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

        if (sessao.getUsuario() == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Não há usuário autenticado.",
                    "Atenção",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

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
                    "Perfil de paciente criado com sucesso!",
                    "Sucesso",
                    JOptionPane.INFORMATION_MESSAGE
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
