import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

public class TelaBiblioteca extends JFrame {
    private static final Color COR_FUNDO = new Color(244, 246, 250);
    private static final Color COR_PAINEL = Color.WHITE;
    private static final Color COR_BORDA = new Color(218, 224, 234);
    private static final Color COR_TITULO = new Color(33, 53, 85);
    private static final Color COR_TEXTO_SECUNDARIO = new Color(108, 120, 140);
    private static final Color COR_BADGE_FUNDO = new Color(232, 239, 249);
    private static final Color COR_BOTAO = new Color(56, 97, 156);

    private Biblioteca biblioteca;
    private JTextField campoTitulo;
    private JTextField campoMatricula;
    private JTextArea areaAcervo;

    public TelaBiblioteca(Biblioteca biblioteca) {
        this.biblioteca = biblioteca;

        setTitle("BiblioTech");
        setSize(860, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(0, 10));
        getContentPane().setBackground(COR_FUNDO);

        JPanel topo = new JPanel(new BorderLayout(8, 10));
        topo.setBackground(COR_FUNDO);
        topo.setBorder(new EmptyBorder(14, 16, 4, 16));

        JLabel tituloTela = new JLabel("BiblioTech");
        tituloTela.setFont(new Font("SansSerif", Font.BOLD, 20));
        tituloTela.setForeground(COR_TITULO);

        JLabel subtituloTela = new JLabel("Empréstimos, devoluções e consulta do acervo");
        subtituloTela.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtituloTela.setForeground(COR_TEXTO_SECUNDARIO);

        JPanel cabecalho = new JPanel(new GridLayout(2, 1, 0, 2));
        cabecalho.setOpaque(false);
        cabecalho.add(tituloTela);
        cabecalho.add(subtituloTela);

        JPanel cartaoFormulario = new JPanel(new GridBagLayout());
        cartaoFormulario.setBackground(COR_PAINEL);
        cartaoFormulario.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(COR_BORDA, 1, true),
                new EmptyBorder(12, 14, 12, 14)));

        Font fonteRotulo = new Font("SansSerif", Font.BOLD, 13);
        Font fonteCampo = new Font("SansSerif", Font.PLAIN, 13);

        JLabel labelTitulo = new JLabel("Titulo do livro:");
        labelTitulo.setFont(fonteRotulo);
        labelTitulo.setForeground(COR_TITULO);

        JLabel labelMatricula = new JLabel("Matricula do leitor:");
        labelMatricula.setFont(fonteRotulo);
        labelMatricula.setForeground(COR_TITULO);

        campoTitulo = new JTextField();
        campoTitulo.setFont(fonteCampo);
        campoTitulo.setPreferredSize(new Dimension(220, 30));

        campoMatricula = new JTextField();
        campoMatricula.setFont(fonteCampo);
        campoMatricula.setPreferredSize(new Dimension(180, 30));

        JButton botaoEmprestar = criarBotao("Emprestar", true);
        JButton botaoDevolver = criarBotao("Devolver", true);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 6, 5, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;
        cartaoFormulario.add(labelTitulo, gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        cartaoFormulario.add(campoTitulo, gbc);

        gbc.gridx = 2;
        gbc.gridy = 0;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        cartaoFormulario.add(botaoEmprestar, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        cartaoFormulario.add(labelMatricula, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 1.0;
        cartaoFormulario.add(campoMatricula, gbc);

        gbc.gridx = 2;
        gbc.gridy = 1;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        cartaoFormulario.add(botaoDevolver, gbc);

        topo.add(cabecalho, BorderLayout.NORTH);
        topo.add(cartaoFormulario, BorderLayout.CENTER);
        add(topo, BorderLayout.NORTH);

        JPanel centro = new JPanel(new BorderLayout(0, 8));
        centro.setBackground(COR_FUNDO);
        centro.setBorder(new EmptyBorder(0, 16, 4, 16));

        JLabel rotuloAcervo = new JLabel("Acervo e situação atual");
        rotuloAcervo.setFont(new Font("SansSerif", Font.BOLD, 13));
        rotuloAcervo.setForeground(COR_TITULO);

        areaAcervo = new JTextArea();
        areaAcervo.setEditable(false);
        areaAcervo.setLineWrap(true);
        areaAcervo.setWrapStyleWord(true);
        areaAcervo.setFont(new Font("Monospaced", Font.PLAIN, 13));
        areaAcervo.setBackground(COR_PAINEL);
        areaAcervo.setForeground(COR_TITULO);
        areaAcervo.setBorder(new EmptyBorder(12, 14, 12, 14));

        JScrollPane painelAcervo = new JScrollPane(areaAcervo);
        painelAcervo.setBorder(new LineBorder(COR_BORDA, 1, true));
        painelAcervo.getViewport().setBackground(COR_PAINEL);

        centro.add(rotuloAcervo, BorderLayout.NORTH);
        centro.add(painelAcervo, BorderLayout.CENTER);
        add(centro, BorderLayout.CENTER);

        JPanel rodape = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        rodape.setBackground(COR_FUNDO);
        rodape.setBorder(new EmptyBorder(0, 16, 10, 16));

        JButton botaoAtualizar = criarBotao("Atualizar acervo", false);
        JButton botaoConsultar = criarBotao("Consultar livros", true);

        rodape.add(botaoAtualizar);
        rodape.add(botaoConsultar);
        add(rodape, BorderLayout.SOUTH);

        botaoEmprestar.addActionListener(e -> emprestar());
        botaoDevolver.addActionListener(e -> devolver());
        botaoAtualizar.addActionListener(e -> atualizarAcervo());
        botaoConsultar.addActionListener(e -> {
            new TelaLivros().setVisible(true);
        });
        atualizarAcervo();
    }

    private JButton criarBotao(String texto, boolean destaque) {
        JButton botao = new JButton(texto);
        botao.setFocusPainted(false);
        botao.setFont(new Font("SansSerif", Font.BOLD, 12));
        botao.setMargin(new Insets(6, 12, 6, 12));
        if (destaque) {
            botao.setBackground(COR_BOTAO);
            botao.setForeground(Color.WHITE);
        } else {
            botao.setBackground(COR_BADGE_FUNDO);
            botao.setForeground(COR_TITULO);
        }
        return botao;
    }

    private void atualizarAcervo() {
        areaAcervo.setText(biblioteca.obterAcervoComoTexto());
        areaAcervo.setCaretPosition(0);
    }

    private void emprestar() {
        String titulo = campoTitulo.getText().trim();
        String matricula = campoMatricula.getText().trim();

        if (titulo.isEmpty() || matricula.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this, "Preencha o titulo e a matricula.");
            return;
        }

        boolean resultado = biblioteca.emprestar(titulo, matricula);
        atualizarAcervo();

        if (resultado) {
            JOptionPane.showMessageDialog(
                    this, "Emprestimo realizado.");
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Emprestimo recusado. Confira o titulo, a matricula, "
                            + "a disponibilidade e o limite do leitor.");
        }
    }

    private void devolver() {
        String titulo = campoTitulo.getText().trim();

        if (titulo.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this, "Preencha o titulo do livro.");
            return;
        }

        boolean resultado = biblioteca.devolver(titulo);
        atualizarAcervo();

        if (resultado) {
            JOptionPane.showMessageDialog(
                    this, "Devolucao registrada.");
        } else {
            JOptionPane.showMessageDialog(
                    this, "Nenhum emprestimo ativo encontrado para esse titulo.");
        }
    }

    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();

        try {
            biblioteca.cadastrarLivro(
                    new Livro("Dom Casmurro", "Machado de Assis", 1899));
            biblioteca.cadastrarLivro(
                    new Livro("Capitaes da Areia", "Jorge Amado", 1937));
        } catch (LivroInvalidoException e) {
            System.err.println("Erro ao cadastrar livro inicial: " + e.getMessage());
        }

        biblioteca.cadastrarLeitor(
                new Leitor("Pedro Alves", "2026010", 1));
        biblioteca.cadastrarLeitor(
                new Leitor("Ana Lima", "2026011", 2));

        SwingUtilities.invokeLater(() -> {
            TelaBiblioteca tela = new TelaBiblioteca(biblioteca);
            tela.setVisible(true);
        });
    }
}