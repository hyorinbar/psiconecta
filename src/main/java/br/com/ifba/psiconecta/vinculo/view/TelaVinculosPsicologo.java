package br.com.ifba.psiconecta.vinculo.view;

import br.com.ifba.psiconecta.app.SessaoUsuario;
import br.com.ifba.psiconecta.usuario.view.TelaMenuPsicologo;
import br.com.ifba.psiconecta.vinculo.controller.VinculoIController;
import br.com.ifba.psiconecta.vinculo.entity.StatusVinculo;
import br.com.ifba.psiconecta.vinculo.entity.Vinculo;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.Image;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class TelaVinculosPsicologo extends JFrame {

    private final SessaoUsuario sessao;
    private final VinculoIController vinculoController;
    private final ApplicationContext contexto;

    private JTable tabela;
    private DefaultTableModel modelo;

    private JLabel lblNomePsicologo;
    private JLabel lblTotal;
    private JLabel lblPendentes;
    private JLabel lblAtivos;

    private JButton btnAceitar;
    private JButton btnRecusar;
    private JButton btnEncerrar;
    private JButton btnAtualizar;
    private JButton btnVoltar;

    private List<Vinculo> vinculosExibidos = new ArrayList<>();

    private final Color AZUL = new Color(38, 108, 159);
    private final Color TURQUESA = new Color(51, 192, 199);
    private final Color AZUL_CLARO = new Color(225, 243, 250);
    private final Color BRANCO = Color.WHITE;
    private final Color CINZA = new Color(100, 115, 125);

    private final DateTimeFormatter FORMATADOR =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public TelaVinculosPsicologo(
            SessaoUsuario sessao,
            VinculoIController vinculoController,
            ApplicationContext contexto) {

        super("PsiConecta - Meus Vínculos");

        this.sessao = sessao;
        this.vinculoController = vinculoController;
        this.contexto = contexto;

        configurarJanela();
        construirTela();
        configurarEventos();
    }

    private void configurarJanela() {

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1070, 629);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void construirTela() {

        JPanel raiz = new JPanel(new GridLayout(1, 1)) {

            private Image fundo;

            {
                java.net.URL recurso =
                        getClass().getResource("/images/BG.png");

                if (recurso != null) {
                    fundo = new ImageIcon(recurso).getImage();
                }
            }

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                if (fundo != null) {
                    g.drawImage(
                            fundo,
                            0, 0,
                            getWidth(),
                            getHeight(),
                            this
                    );
                } else {
                    g.setColor(AZUL_CLARO);
                    g.fillRect(0, 0, getWidth(), getHeight());
                }
            }
        };

        JPanel principal = new JPanel(new BorderLayout(20, 18));

        principal.setBackground(
                new Color(255, 255, 255, 238)
        );

        principal.setBorder(
                BorderFactory.createEmptyBorder(25, 35, 22, 35)
        );

        principal.setPreferredSize(new Dimension(930, 535));

        principal.add(criarCabecalho(), BorderLayout.NORTH);
        principal.add(criarConteudo(), BorderLayout.CENTER);
        principal.add(criarRodape(), BorderLayout.SOUTH);

        raiz.add(principal);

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
                new Font("SansSerif", Font.BOLD, 27)
        );

        lblLogo.setForeground(AZUL);

        JLabel lblTipo = new JLabel("ÁREA DO PSICÓLOGO");

        lblTipo.setFont(
                new Font("SansSerif", Font.BOLD, 11)
        );

        lblTipo.setForeground(TURQUESA);

        lblLogo.setAlignmentX(LEFT_ALIGNMENT);
        lblTipo.setAlignmentX(LEFT_ALIGNMENT);

        identificacao.add(lblLogo);
        identificacao.add(Box.createVerticalStrut(4));
        identificacao.add(lblTipo);

        JPanel usuario = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        usuario.setOpaque(false);

        lblNomePsicologo = new JLabel("Psicólogo");

        lblNomePsicologo.setFont(
                new Font("SansSerif", Font.BOLD, 13)
        );

        lblNomePsicologo.setForeground(AZUL);

        usuario.add(lblNomePsicologo);

        cabecalho.add(identificacao, BorderLayout.WEST);
        cabecalho.add(usuario, BorderLayout.EAST);

        return cabecalho;
    }

    private JPanel criarConteudo() {

        JPanel conteudo = new JPanel(new BorderLayout(15, 15));

        conteudo.setOpaque(false);

        JPanel topo = new JPanel();

        topo.setOpaque(false);

        topo.setLayout(
                new BoxLayout(
                        topo,
                        BoxLayout.Y_AXIS
                )
        );

        JLabel titulo = new JLabel("Meus vínculos");

        titulo.setFont(
                new Font("SansSerif", Font.BOLD, 24)
        );

        titulo.setForeground(AZUL);

        JLabel subtitulo = new JLabel(
                "Gerencie suas solicitações e acompanhe seus pacientes."
        );

        subtitulo.setFont(
                new Font("SansSerif", Font.PLAIN, 13)
        );

        subtitulo.setForeground(CINZA);

        titulo.setAlignmentX(LEFT_ALIGNMENT);
        subtitulo.setAlignmentX(LEFT_ALIGNMENT);

        topo.add(titulo);
        topo.add(Box.createVerticalStrut(5));
        topo.add(subtitulo);
        topo.add(Box.createVerticalStrut(15));
        topo.add(criarResumo());

        conteudo.add(topo, BorderLayout.NORTH);

        conteudo.add(criarTabela(), BorderLayout.CENTER);

        return conteudo;
    }

    private JPanel criarResumo() {

        JPanel resumo = new JPanel(
                new GridLayout(1, 3, 12, 0)
        );

        resumo.setOpaque(false);

        lblTotal = new JLabel("0");
        lblPendentes = new JLabel("0");
        lblAtivos = new JLabel("0");

        resumo.add(
                criarIndicador(
                        "Total de vínculos",
                        lblTotal,
                        AZUL
                )
        );

        resumo.add(
                criarIndicador(
                        "Solicitações pendentes",
                        lblPendentes,
                        TURQUESA
                )
        );

        resumo.add(
                criarIndicador(
                        "Pacientes ativos",
                        lblAtivos,
                        new Color(58, 151, 112)
                )
        );

        resumo.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 65)
        );

        resumo.setAlignmentX(LEFT_ALIGNMENT);

        return resumo;
    }

    private JPanel criarIndicador(
            String descricao,
            JLabel valor,
            Color cor) {

        JPanel painel = new JPanel(new BorderLayout(5, 3));

        painel.setBackground(BRANCO);

        painel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(220, 233, 239)
                        ),
                        BorderFactory.createEmptyBorder(
                                7, 13, 7, 13
                        )
                )
        );

        valor.setFont(
                new Font("SansSerif", Font.BOLD, 20)
        );

        valor.setForeground(cor);

        JLabel lblDescricao = new JLabel(descricao);

        lblDescricao.setFont(
                new Font("SansSerif", Font.PLAIN, 11)
        );

        lblDescricao.setForeground(CINZA);

        painel.add(valor, BorderLayout.WEST);
        painel.add(lblDescricao, BorderLayout.CENTER);

        return painel;
    }

    private JScrollPane criarTabela() {

        modelo = new DefaultTableModel(
                new Object[]{
                    "ID",
                    "Nome do paciente",
                    "CPF",
                    "Data da solicitação",
                    "Status"
                },
                0
        ) {

            @Override
            public boolean isCellEditable(
                    int linha,
                    int coluna) {

                return false;
            }
        };

        tabela = new JTable(modelo);

        tabela.setFont(
                new Font("SansSerif", Font.PLAIN, 12)
        );

        tabela.setRowHeight(34);

        tabela.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        tabela.setGridColor(
                new Color(230, 237, 241)
        );

        tabela.setShowVerticalLines(false);
        tabela.setShowHorizontalLines(true);

        tabela.setSelectionBackground(
                new Color(218, 239, 247)
        );

        tabela.setSelectionForeground(AZUL);

        tabela.getTableHeader().setFont(
                new Font("SansSerif", Font.BOLD, 12)
        );

        tabela.getTableHeader().setBackground(AZUL);
        tabela.getTableHeader().setForeground(BRANCO);

        tabela.getTableHeader().setPreferredSize(
                new Dimension(0, 36)
        );

        tabela.getColumnModel()
                .getColumn(0)
                .setPreferredWidth(45);

        tabela.getColumnModel()
                .getColumn(1)
                .setPreferredWidth(220);

        tabela.getColumnModel()
                .getColumn(2)
                .setPreferredWidth(130);

        tabela.getColumnModel()
                .getColumn(3)
                .setPreferredWidth(180);

        tabela.getColumnModel()
                .getColumn(4)
                .setPreferredWidth(110);

        JScrollPane scroll = new JScrollPane(tabela);

        scroll.setBorder(
                BorderFactory.createLineBorder(
                        new Color(215, 230, 238)
                )
        );

        scroll.getViewport().setBackground(BRANCO);

        return scroll;
    }

    private JPanel criarRodape() {

        JPanel rodape = new JPanel(new BorderLayout());

        rodape.setOpaque(false);

        JPanel acoes = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 8, 0)
        );

        acoes.setOpaque(false);

        btnAceitar = criarBotao(
                "Aceitar",
                new Color(58, 151, 112),
                BRANCO
        );

        btnRecusar = criarBotao(
                "Recusar",
                new Color(207, 91, 91),
                BRANCO
        );

        btnEncerrar = criarBotao(
                "Encerrar vínculo",
                new Color(230, 157, 75),
                BRANCO
        );

        btnAtualizar = criarBotao(
                "Atualizar",
                AZUL_CLARO,
                AZUL
        );

        btnVoltar = criarBotao(
                "Voltar ao menu",
                AZUL,
                BRANCO
        );

        btnAceitar.setEnabled(false);
        btnRecusar.setEnabled(false);
        btnEncerrar.setEnabled(false);

        acoes.add(btnAceitar);
        acoes.add(btnRecusar);
        acoes.add(btnEncerrar);
        acoes.add(btnAtualizar);

        rodape.add(acoes, BorderLayout.WEST);
        rodape.add(btnVoltar, BorderLayout.EAST);

        return rodape;
    }

    private JButton criarBotao(
            String texto,
            Color fundo,
            Color corTexto) {

        JButton botao = new JButton(texto);

        botao.setFont(
                new Font("SansSerif", Font.BOLD, 11)
        );

        botao.setForeground(corTexto);
        botao.setBackground(fundo);

        botao.setFocusPainted(false);
        botao.setBorderPainted(false);
        botao.setOpaque(true);

        botao.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        botao.setBorder(
                BorderFactory.createEmptyBorder(
                        10, 14, 10, 14
                )
        );

        return botao;
    }

    private void configurarEventos() {

        btnAtualizar.addActionListener(
                e -> carregarVinculos()
        );

        btnAceitar.addActionListener(
                e -> aceitarVinculo()
        );

        btnRecusar.addActionListener(
                e -> recusarVinculo()
        );

        btnEncerrar.addActionListener(
                e -> encerrarVinculo()
        );

        btnVoltar.addActionListener(e -> {

            contexto.getBean(
                    TelaMenuPsicologo.class
            ).setVisible(true);

            dispose();
        });

        tabela.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {
                atualizarBotoes();
            }
        });
    }

    private void carregarVinculos() {

        if (sessao.getPsicologo() == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Não foi encontrado um perfil de psicólogo na sessão.",
                    "Atenção",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        try {

            vinculosExibidos =
                    vinculoController.listarDoPsicologo(
                            sessao.getPsicologo()
                    );

            modelo.setRowCount(0);

            int totalPendentes = 0;
            int totalAtivos = 0;

            for (Vinculo vinculo : vinculosExibidos) {

                String nome = vinculo.getPaciente()
                        .getUsuario()
                        .getNome();

                String cpf = vinculo.getPaciente()
                        .getUsuario()
                        .getCpf();

                String data = vinculo.getDataSolicitacao() == null
                        ? "Não informada"
                        : vinculo.getDataSolicitacao()
                                .format(FORMATADOR);

                modelo.addRow(new Object[]{
                    vinculo.getId(),
                    nome,
                    cpf,
                    data,
                    traduzirStatus(vinculo.getStatus())
                });

                if (vinculo.getStatus() == StatusVinculo.PENDENTE) {
                    totalPendentes++;
                }

                if (vinculo.getStatus() == StatusVinculo.ATIVO) {
                    totalAtivos++;
                }
            }

            lblTotal.setText(
                    String.valueOf(vinculosExibidos.size())
            );

            lblPendentes.setText(
                    String.valueOf(totalPendentes)
            );

            lblAtivos.setText(
                    String.valueOf(totalAtivos)
            );

            atualizarBotoes();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Não foi possível carregar os vínculos:\n"
                    + e.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private String traduzirStatus(StatusVinculo status) {

        if (status == null) {
            return "Desconhecido";
        }

        switch (status) {

            case PENDENTE:
                return "Pendente";

            case ATIVO:
                return "Ativo";

            case RECUSADO:
                return "Recusado";

            case ENCERRADO:
                return "Encerrado";

            default:
                return status.toString();
        }
    }

    private Vinculo obterVinculoSelecionado() {

        int linha = tabela.getSelectedRow();

        if (linha == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Selecione um vínculo na tabela.",
                    "Atenção",
                    JOptionPane.WARNING_MESSAGE
            );

            return null;
        }

        return vinculosExibidos.get(
                tabela.convertRowIndexToModel(linha)
        );
    }

    private void aceitarVinculo() {

        Vinculo vinculo = obterVinculoSelecionado();

        if (vinculo == null) {
            return;
        }

        if (vinculo.getStatus() != StatusVinculo.PENDENTE) {

            JOptionPane.showMessageDialog(
                    this,
                    "Selecione uma solicitação pendente.",
                    "Atenção",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int resposta = JOptionPane.showConfirmDialog(
                this,
                "Deseja aceitar a solicitação deste paciente?",
                "Aceitar solicitação",
                JOptionPane.YES_NO_OPTION
        );

        if (resposta != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            vinculoController.aceitar(
                    vinculo.getId(),
                    sessao.getPsicologo()
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Solicitação aceita com sucesso!",
                    "Sucesso",
                    JOptionPane.INFORMATION_MESSAGE
            );

            carregarVinculos();

        } catch (Exception e) {
            mostrarErro(e);
        }
    }

    private void recusarVinculo() {

        Vinculo vinculo = obterVinculoSelecionado();

        if (vinculo == null) {
            return;
        }

        if (vinculo.getStatus() != StatusVinculo.PENDENTE) {

            JOptionPane.showMessageDialog(
                    this,
                    "Selecione uma solicitação pendente.",
                    "Atenção",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int resposta = JOptionPane.showConfirmDialog(
                this,
                "Deseja recusar a solicitação deste paciente?",
                "Recusar solicitação",
                JOptionPane.YES_NO_OPTION
        );

        if (resposta != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            vinculoController.recusar(
                    vinculo.getId(),
                    sessao.getPsicologo()
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Solicitação recusada.",
                    "Sucesso",
                    JOptionPane.INFORMATION_MESSAGE
            );

            carregarVinculos();

        } catch (Exception e) {
            mostrarErro(e);
        }
    }

    private void encerrarVinculo() {

        Vinculo vinculo = obterVinculoSelecionado();

        if (vinculo == null) {
            return;
        }

        if (vinculo.getStatus() != StatusVinculo.ATIVO) {

            JOptionPane.showMessageDialog(
                    this,
                    "Só é possível encerrar vínculos ativos.",
                    "Atenção",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int resposta = JOptionPane.showConfirmDialog(
                this,
                "Deseja realmente encerrar o vínculo com este paciente?",
                "Encerrar vínculo",
                JOptionPane.YES_NO_OPTION
        );

        if (resposta != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            vinculoController.encerrar(
                    vinculo.getId(),
                    sessao.getPsicologo()
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Vínculo encerrado com sucesso!",
                    "Sucesso",
                    JOptionPane.INFORMATION_MESSAGE
            );

            carregarVinculos();

        } catch (Exception e) {
            mostrarErro(e);
        }
    }

    private void mostrarErro(Exception e) {

        JOptionPane.showMessageDialog(
                this,
                e.getMessage() == null
                ? "Ocorreu um erro ao realizar a operação."
                : e.getMessage(),
                "Erro",
                JOptionPane.ERROR_MESSAGE
        );
    }

    private void atualizarBotoes() {

        int linha = tabela.getSelectedRow();

        btnAceitar.setEnabled(false);
        btnRecusar.setEnabled(false);
        btnEncerrar.setEnabled(false);

        if (linha == -1) {
            return;
        }

        Vinculo vinculo = vinculosExibidos.get(
                tabela.convertRowIndexToModel(linha)
        );

        if (vinculo.getStatus() == StatusVinculo.PENDENTE) {

            btnAceitar.setEnabled(true);
            btnRecusar.setEnabled(true);

        } else if (vinculo.getStatus() == StatusVinculo.ATIVO) {

            btnEncerrar.setEnabled(true);
        }
    }

    @Override
    public void setVisible(boolean visivel) {

        if (visivel && modelo != null) {

            if (sessao.getUsuario() != null) {
                lblNomePsicologo.setText(
                        sessao.getUsuario().getNome()
                );
            }

            carregarVinculos();
        }

        super.setVisible(visivel);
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
