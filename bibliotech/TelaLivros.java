import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import javax.imageio.ImageIO;

public class TelaLivros extends JFrame {

    private static final Color COR_FUNDO = new Color(244, 246, 250);
    private static final Color COR_CARD = Color.WHITE;
    private static final Color COR_CARD_SELECIONADO = new Color(232, 239, 249);
    private static final Color COR_BORDA = new Color(218, 224, 234);
    private static final Color COR_BORDA_SELECIONADA = new Color(56, 97, 156);
    private static final Color COR_TITULO = new Color(33, 53, 85);
    private static final Color COR_TEXTO_SECUNDARIO = new Color(108, 120, 140);
    private static final Color COR_BADGE_FUNDO = new Color(232, 239, 249);
    private static final Color COR_BOTAO = new Color(56, 97, 156);

    private final LivroDAO dao = new LivroDAO();

    private final JPanel painelLista = new JPanel();
    private final JTextField campoId = new JTextField(8);
    private final JTextField campoTitulo = new JTextField(18);
    private final JLabel status = new JLabel("Pronto.");

    private Integer livroSelecionadoId = null;
    private JPanel cardSelecionado = null;

    public TelaLivros() {

        setTitle("BiblioTech - Catálogo de Livros");
        setSize(950, 540);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout(0, 8));
        getContentPane().setBackground(COR_FUNDO);

        JPanel topo = new JPanel(new BorderLayout(6, 8));
        topo.setBackground(COR_FUNDO);
        topo.setBorder(new EmptyBorder(12, 14, 4, 14));

        JLabel tituloTela = new JLabel("Catálogo BiblioTech");
        tituloTela.setFont(new Font("SansSerif", Font.BOLD, 20));
        tituloTela.setForeground(COR_TITULO);

        JLabel subtituloTela = new JLabel("Explore os livros cadastrados no acervo");
        subtituloTela.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtituloTela.setForeground(COR_TEXTO_SECUNDARIO);

        JPanel cabecalho = new JPanel(new GridLayout(2, 1, 0, 2));
        cabecalho.setOpaque(false);
        cabecalho.add(tituloTela);
        cabecalho.add(subtituloTela);

        JPanel controles = new JPanel(new GridLayout(2, 1, 4, 6));
        controles.setBackground(COR_CARD);
        controles.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(COR_BORDA, 1, true),
                new EmptyBorder(8, 10, 8, 10)));

        JPanel linhaBusca = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 2));
        linhaBusca.setOpaque(false);

        JPanel linhaAcoes = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 2));
        linhaAcoes.setOpaque(false);

        JButton atualizar = criarBotao("Atualizar listagem", false);
        JButton buscar = criarBotao("Buscar por ID", true);
        JButton botaoBuscarTitulo = criarBotao("Buscar por título", true);
        JButton mostrarTodos = criarBotao("Mostrar todos", false);
        JButton botaoCapa = criarBotao("Selecionar capa", false);
        JButton botaoNovo = criarBotao("Novo livro", true);

        linhaBusca.add(new JLabel("ID:"));
        linhaBusca.add(campoId);
        linhaBusca.add(buscar);

        linhaBusca.add(new JLabel("Título:"));
        linhaBusca.add(campoTitulo);
        linhaBusca.add(botaoBuscarTitulo);

        linhaAcoes.add(atualizar);
        linhaAcoes.add(mostrarTodos);
        linhaAcoes.add(botaoCapa);
        linhaAcoes.add(botaoNovo);

        controles.add(linhaBusca);
        controles.add(linhaAcoes);

        topo.add(cabecalho, BorderLayout.NORTH);
        topo.add(controles, BorderLayout.CENTER);

        painelLista.setLayout(new BoxLayout(painelLista, BoxLayout.Y_AXIS));
        painelLista.setBackground(COR_FUNDO);
        painelLista.setBorder(new EmptyBorder(4, 14, 10, 14));

        JScrollPane scroll = new JScrollPane(painelLista);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(COR_FUNDO);
        scroll.getVerticalScrollBar().setUnitIncrement(18);

        status.setBorder(new EmptyBorder(4, 14, 8, 14));
        status.setFont(new Font("SansSerif", Font.PLAIN, 12));
        status.setForeground(COR_TEXTO_SECUNDARIO);

        add(topo, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(status, BorderLayout.SOUTH);

        atualizar.addActionListener(e -> carregarLivros());

        mostrarTodos.addActionListener(e -> {
            campoId.setText("");
            campoTitulo.setText("");
            carregarLivros();
        });

        buscar.addActionListener(e -> buscarLivro());
        botaoBuscarTitulo.addActionListener(e -> buscarPorTitulo());
        botaoCapa.addActionListener(e -> selecionarCapa());
        botaoNovo.addActionListener(e -> novoLivro());
        campoTitulo.addActionListener(e -> buscarPorTitulo());

        carregarLivros();
    }

    private JButton criarBotao(String texto, boolean destaque) {
        JButton botao = new JButton(texto);
        botao.setFocusPainted(false);
        botao.setFont(new Font("SansSerif", Font.BOLD, 12));
        if (destaque) {
            botao.setBackground(COR_BOTAO);
            botao.setForeground(Color.WHITE);
        } else {
            botao.setBackground(COR_BADGE_FUNDO);
            botao.setForeground(COR_TITULO);
        }
        return botao;
    }

    private void carregarLivros() {

        List<Livro> livros = dao.listarLivros();

        exibirLivros(livros);

        if (livros.isEmpty()) {
            status.setText("Nenhum livro encontrado ou banco indisponível.");
            JOptionPane.showMessageDialog(
                    this,
                    "Não foi possível carregar os livros. Verifique se o banco está aberto e acessível.",
                    "Aviso de conexão",
                    JOptionPane.WARNING_MESSAGE
            );
        } else {
            status.setText("Livros encontrados: " + livros.size());
        }
    }

    private void exibirLivros(List<Livro> livros) {
        painelLista.removeAll();
        cardSelecionado = null;
        livroSelecionadoId = null;

        for (Livro livro : livros) {
            painelLista.add(criarCardLivro(livro));
            painelLista.add(Box.createVerticalStrut(10));
        }

        painelLista.revalidate();
        painelLista.repaint();
    }

    private JPanel criarCardLivro(Livro livro) {
        JPanel card = new JPanel(new BorderLayout(16, 0));
        card.setBackground(COR_CARD);
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(COR_BORDA, 1, true),
                new EmptyBorder(12, 14, 12, 14)));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 155));

        JLabel labelCapa = new JLabel();
        labelCapa.setPreferredSize(new Dimension(95, 125));
        labelCapa.setHorizontalAlignment(SwingConstants.CENTER);
        labelCapa.setVerticalAlignment(SwingConstants.CENTER);
        labelCapa.setOpaque(true);
        labelCapa.setBackground(new Color(248, 250, 252));
        labelCapa.setBorder(new LineBorder(COR_BORDA, 1, true));

        ImageIcon miniatura = carregarMiniatura(livro.getCapa());
        if (miniatura != null) {
            labelCapa.setIcon(miniatura);
        } else {
            labelCapa.setText("Sem capa");
            labelCapa.setFont(new Font("SansSerif", Font.PLAIN, 12));
            labelCapa.setForeground(COR_TEXTO_SECUNDARIO);
        }

        JPanel info = new JPanel();
        info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));
        info.setOpaque(false);

        JLabel labelTitulo = new JLabel(livro.getTitulo());
        labelTitulo.setFont(new Font("SansSerif", Font.BOLD, 17));
        labelTitulo.setForeground(COR_TITULO);
        labelTitulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel labelAutor = new JLabel(livro.getAutor() + "  •  ID #" + livro.getId());
        labelAutor.setFont(new Font("SansSerif", Font.PLAIN, 13));
        labelAutor.setForeground(COR_TEXTO_SECUNDARIO);
        labelAutor.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel labelAno = new JLabel(" " + livro.getAno() + " ");
        labelAno.setFont(new Font("SansSerif", Font.BOLD, 12));
        labelAno.setForeground(COR_TITULO);
        labelAno.setBackground(COR_BADGE_FUNDO);
        labelAno.setOpaque(true);
        labelAno.setBorder(new EmptyBorder(3, 8, 3, 8));
        labelAno.setAlignmentX(Component.LEFT_ALIGNMENT);

        info.add(labelTitulo);
        info.add(Box.createVerticalStrut(4));
        info.add(labelAutor);
        info.add(Box.createVerticalStrut(10));
        info.add(labelAno);

        card.add(labelCapa, BorderLayout.WEST);
        card.add(info, BorderLayout.CENTER);

        card.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                selecionarCard(card, livro.getId());
            }
        });

        return card;
    }

    private void selecionarCard(JPanel card, int idLivro) {
        if (cardSelecionado != null) {
            cardSelecionado.setBackground(COR_CARD);
            cardSelecionado.setBorder(BorderFactory.createCompoundBorder(
                    new LineBorder(COR_BORDA, 1, true),
                    new EmptyBorder(12, 14, 12, 14)));
        }

        cardSelecionado = card;
        livroSelecionadoId = idLivro;

        cardSelecionado.setBackground(COR_CARD_SELECIONADO);
        cardSelecionado.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(COR_BORDA_SELECIONADA, 2, true),
                new EmptyBorder(11, 13, 11, 13)));

        status.setText("Livro selecionado: ID #" + idLivro);
    }

    private void buscarLivro() {

        String texto = campoId.getText().trim();

        int id;

        try {

            id = Integer.parseInt(texto);

            if (id <= 0) {
                throw new IllegalArgumentException(
                        "O ID deve ser positivo.");
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Informe um número inteiro válido.");

            return;

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage());

            return;
        }

        Livro livro = dao.buscarLivroPorId(id);

        if (livro == null) {

            exibirLivros(List.of());
            status.setText("Livro não encontrado ou banco indisponível (ID " + id + ")");
            JOptionPane.showMessageDialog(
                    this,
                    "Livro não encontrado ou falha ao consultar o banco.");

        } else {

            exibirLivros(List.of(livro));
            status.setText("Livro encontrado: " + livro.getTitulo());
        }
    }

    private void buscarPorTitulo() {

        String titulo = campoTitulo.getText().trim();

        if (titulo.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Informe o título do livro.",
                    "Campo obrigatório",
                    JOptionPane.WARNING_MESSAGE);

            return;
        }

        List<Livro> livros = dao.buscarLivrosPorTitulo(titulo);

        exibirLivros(livros);
        status.setText("Livros encontrados: " + livros.size());

        if (livros.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Nenhum livro encontrado ou falha ao consultar o banco.");
        }
    }

    private void selecionarCapa() {

        if (livroSelecionadoId == null) {
            JOptionPane.showMessageDialog(this, "Clique em um livro para selecionar.");
            return;
        }

        int idLivro = livroSelecionadoId;

        JFileChooser seletor = new JFileChooser();
        seletor.setDialogTitle("Selecione a capa do livro");
        seletor.setFileFilter(
                new javax.swing.filechooser.FileNameExtensionFilter(
                        "Imagens JPG e PNG", "jpg", "jpeg", "png"));

        if (seletor.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }

        Path arquivoSelecionado = seletor.getSelectedFile().toPath();

        try {

            String caminho = ImagemLivro.salvar(
                arquivoSelecionado, idLivro
            );

            System.out.println(
                "Imagem salva em: " + caminho
            );

            boolean atualizado = dao.atualizarCapa(
                idLivro, caminho.replace('\\', '/')
            );

            if (!atualizado) {
                JOptionPane.showMessageDialog(
                    this,
                    "Não foi possível atualizar a capa no banco.",
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            carregarLivros();
            JOptionPane.showMessageDialog(this, "Capa salva com sucesso!");

        } catch (PersistenciaException e) {

            status.setText("Erro ao atualizar capa no banco.");
            JOptionPane.showMessageDialog(
                this,
                "Não foi possível atualizar a capa. Verifique a conexão com o MariaDB.",
                "Erro de conexão",
                JOptionPane.ERROR_MESSAGE
            );

        } catch (java.io.IOException e) {

            JOptionPane.showMessageDialog(
                this,
                "Não foi possível salvar a imagem.",
                "Erro",
                JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();
        }
    }

    private ImageIcon carregarMiniatura(String caminho) {

        if (caminho == null || caminho.isBlank()) {
            return null;
        }

        File arquivo = new File(caminho);

        if (!arquivo.isFile()) {
            return null;
        }

        try {

            BufferedImage imagem = ImageIO.read(arquivo);

            if (imagem == null) {
                return null;
            }

            Image reduzida = imagem.getScaledInstance(90, 120, Image.SCALE_SMOOTH);

            return new ImageIcon(reduzida);

        } catch (IOException e) {
            return null;
        }
    }

    private void novoLivro() {

        new TelaCadastroLivro(this).setVisible(true);

        carregarLivros();
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new TelaLivros().setVisible(true);
        });
    }
}