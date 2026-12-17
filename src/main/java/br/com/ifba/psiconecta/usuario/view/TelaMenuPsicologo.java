package br.com.ifba.psiconecta.usuario.view;

import br.com.ifba.psiconecta.app.SessaoUsuario;
import br.com.ifba.psiconecta.infrastructure.exception.NegocioException;
import br.com.ifba.psiconecta.registrohumor.view.TelaAcompanhamentoPsicologo;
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
                        this::abrirAcompanhamento
                )
        );

        grade.add(
                criarCartao(
                        "Meu perfil",
                        "Seus dados, senha e informações profissionais.",
                        this::abrirMinhaConta
                )
        );

        conteudo.add(grade);

        return conteudo;
    }

    private JPanel criarCartao(
            String titulo,
            String descricao,
            Runnable acao) {

        JPanel cartao = new JPanel(new BorderLayout(15, 5));

        cartao.setBackground(BRANCO);

        cartao.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(210, 230, 240),
                                1
                        ),
                        new EmptyBorder(15, 18, 15, 18)
                )
        );

        JPanel painelTexto = new JPanel();

        painelTexto.setOpaque(false);
        painelTexto.setLayout(
                new BoxLayout(painelTexto, BoxLayout.Y_AXIS)
        );

        JLabel lblTitulo = new JLabel(titulo);

        lblTitulo.setFont(
                new Font("SansSerif", Font.BOLD, 16)
        );

        lblTitulo.setForeground(AZUL);

        JLabel lblDescricao = new JLabel(
                "<html><div style='width:190px'>"
                + descricao
                + "</div></html>"
        );

        lblDescricao.setFont(
                new Font("SansSerif", Font.PLAIN, 12)
        );

        lblDescricao.setForeground(CINZA);

        painelTexto.add(lblTitulo);
        painelTexto.add(Box.createVerticalStrut(8));
        painelTexto.add(lblDescricao);

        JButton btnAcessar = criarBotao(
                "Acessar",
                TURQUESA,
                BRANCO
        );

        btnAcessar.setPreferredSize(new Dimension(90, 15));

        btnAcessar.setMinimumSize(new Dimension(90, 15));

        btnAcessar.setMaximumSize(new Dimension(90, 15));

        if (acao != null) {
            btnAcessar.addActionListener(e -> acao.run());
        } else {
            btnAcessar.setText("Em breve");
            btnAcessar.setEnabled(false);
        }

        cartao.add(painelTexto, BorderLayout.CENTER);
        cartao.add(btnAcessar, BorderLayout.EAST);

        return cartao;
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

    private void abrirMinhaConta() {

        contexto.getBean(
                TelaMinhaConta3.class
        ).abrir(TelaMenuPsicologo.class);

        dispose();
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
    
    private void abrirAcompanhamento() {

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
                TelaAcompanhamentoPsicologo.class
        ).setVisible(true);

        dispose();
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
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        background = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Login Page");
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panel.setBackground(new java.awt.Color(0, 0, 0, 80));

        jLabel1.setFont(new java.awt.Font("sansserif", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(38, 108, 159));
        jLabel1.setText("Olá, Psicólogo!");

        jLabel3.setFont(new java.awt.Font("sansserif", 1, 24)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(38, 108, 159));
        jLabel3.setText("PsiConecta");

        jLabel4.setFont(new java.awt.Font("sansserif", 1, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(225, 243, 250));
        jLabel4.setText("Área do Psicólogo");

        jLabel5.setFont(new java.awt.Font("sansserif", 1, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(225, 243, 250));
        jLabel5.setText("Gerencie seus atendimentos e acompanhe seus pacientes.");

        jPanel1.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel2.setFont(new java.awt.Font("sansserif", 1, 16)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(38, 108, 159));
        jLabel2.setText("Meus Vinculos");

        jLabel9.setForeground(new java.awt.Color(90, 110, 125));
        jLabel9.setText("Visualize solicitações e pacientes vinculados.");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel9)
                    .addComponent(jLabel2))
                .addContainerGap(73, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel9)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel5.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel8.setFont(new java.awt.Font("sansserif", 1, 16)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(38, 108, 159));
        jLabel8.setText("Agenda");

        jLabel10.setForeground(new java.awt.Color(90, 110, 125));
        jLabel10.setText("Organize seus atendimentos.");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel10)
                    .addComponent(jLabel8))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel10)
                .addContainerGap(42, Short.MAX_VALUE))
        );

        jPanel6.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel6.setFont(new java.awt.Font("sansserif", 1, 16)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(38, 108, 159));
        jLabel6.setText("Evolução dos Pacientes");

        jLabel11.setForeground(new java.awt.Color(90, 110, 125));
        jLabel11.setText("Acompanhe os registros emocionais.");

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel11)
                    .addComponent(jLabel6))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel11)
                .addContainerGap(40, Short.MAX_VALUE))
        );

        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel7.setFont(new java.awt.Font("sansserif", 1, 16)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(38, 108, 159));
        jLabel7.setText("Meu Perfil");

        jLabel12.setForeground(new java.awt.Color(90, 110, 125));
        jLabel12.setText("Consulte suas informações profissionais.");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel12)
                    .addComponent(jLabel7))
                .addContainerGap(100, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel12)
                .addContainerGap(39, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout panelLayout = new javax.swing.GroupLayout(panel);
        panel.setLayout(panelLayout);
        panelLayout.setHorizontalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelLayout.createSequentialGroup()
                .addGap(51, 51, 51)
                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelLayout.createSequentialGroup()
                        .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(panelLayout.createSequentialGroup()
                        .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 40, Short.MAX_VALUE)
                        .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addContainerGap(52, Short.MAX_VALUE))))
        );
        panelLayout.setVerticalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelLayout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel4)
                .addGap(18, 18, 18)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel5)
                .addGap(18, 18, 18)
                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(47, 47, 47)
                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(20, Short.MAX_VALUE))
        );

        getContentPane().add(panel, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 70, 860, 470));

        background.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/BG.png"))); // NOI18N
        getContentPane().add(background, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1070, 600));

        jLabel13.setText("jLabel13");
        getContentPane().add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 50, -1, -1));

        setSize(new java.awt.Dimension(1070, 629));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel background;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel panel;
    // End of variables declaration//GEN-END:variables
}
