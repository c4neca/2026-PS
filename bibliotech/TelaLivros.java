import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TelaLivros extends JFrame {

    private final LivroDAO dao = new LivroDAO();

    private final DefaultTableModel modelo;
    private final JTable tabela;

    private final JTextField campoId = new JTextField(8);

    private final JTextField campoTitulo = new JTextField(18);

    private final JLabel status = new JLabel("Pronto.");

    public TelaLivros() {

        setTitle("BiblioTech - Consulta de Livros");
        setSize(950, 480);
        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout(8, 8));

        modelo = new DefaultTableModel(
                new Object[] {
                        "ID", "Título", "Autor", "Ano"
                }, 0) {
            @Override
            public boolean isCellEditable(
                    int linha, int coluna) {
                return false;
            }
        };

        tabela = new JTable(modelo);
        tabela.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);

        add(
                new JScrollPane(tabela),
                BorderLayout.CENTER);

        JPanel controles = new JPanel(
                new GridLayout(2, 1));

        JPanel linhaBusca = new JPanel(
                new FlowLayout(FlowLayout.LEFT));

        JPanel linhaAcoes = new JPanel(
                new FlowLayout(FlowLayout.LEFT));

        JButton atualizar = new JButton("Atualizar listagem");

        JButton buscar = new JButton("Buscar por ID");

        JButton botaoBuscarTitulo = new JButton("Buscar por título");

        JButton mostrarTodos = new JButton("Mostrar todos");

        JButton botaoCapa = new JButton("Selecionar capa");

        linhaBusca.add(new JLabel("ID do livro:"));
        linhaBusca.add(campoId);
        linhaBusca.add(buscar);

        linhaBusca.add(new JLabel("Título:"));
        linhaBusca.add(campoTitulo);
        linhaBusca.add(botaoBuscarTitulo);

        linhaAcoes.add(atualizar);
        linhaAcoes.add(mostrarTodos);
        linhaAcoes.add(botaoCapa);

        controles.add(linhaBusca);
        controles.add(linhaAcoes);

        add(controles, BorderLayout.NORTH);
        add(status, BorderLayout.SOUTH);

        atualizar.addActionListener(
                e -> carregarLivros());

        mostrarTodos.addActionListener(
                e -> {
                    campoId.setText("");
                    campoTitulo.setText("");
                    carregarLivros();
                });

        buscar.addActionListener(
                e -> buscarLivro());

        botaoBuscarTitulo.addActionListener(
                e -> buscarPorTitulo());

        botaoCapa.addActionListener(
                e -> selecionarCapa());

        campoTitulo.addActionListener(
                e -> buscarPorTitulo());

        carregarLivros();
    }

    private void carregarLivros() {

        modelo.setRowCount(0);

        List<Livro> livros = dao.listarLivros();

        for (Livro livro : livros) {
            adicionarLinha(livro);
        }

        status.setText(
                "Livros apresentados: " + livros.size());
    }

    private void adicionarLinha(Livro livro) {

        modelo.addRow(new Object[] {
                livro.getId(),
                livro.getTitulo(),
                livro.getAutor(),
                livro.getAno()
        });
    }

    private void buscarLivro() {

        String texto = campoId.getText().trim();

        int id;

        try {
            id = Integer.parseInt(texto);

            if (id <= 0) {
                throw new NumberFormatException();
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Informe um ID inteiro positivo.",
                    "Entrada inválida",
                    JOptionPane.WARNING_MESSAGE);

            return;
        }

        Livro livro = dao.buscarLivroPorId(id);

        modelo.setRowCount(0);

        if (livro == null) {

            status.setText(
                    "Nenhum livro encontrado para o ID " + id);

            JOptionPane.showMessageDialog(
                    this,
                    "Livro não encontrado.");

        } else {

            adicionarLinha(livro);

            status.setText(
                    "Livro encontrado: " + livro.getTitulo());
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

        modelo.setRowCount(0);

        for (Livro livro : livros) {
            adicionarLinha(livro);
        }

        status.setText(
                "Livros encontrados: " +
                        livros.size());

        if (livros.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Nenhum livro encontrado.");
        }
    }

    private void selecionarCapa() {

        int linha = tabela.getSelectedRow();

        if (linha == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Selecione um livro na tabela.");
            return;
        }

        int linhaModelo = tabela.convertRowIndexToModel(linha);

        int id = (int) modelo.getValueAt(
                linhaModelo, 0);

        JFileChooser seletor = new JFileChooser();

        seletor.setDialogTitle(
                "Selecione a capa do livro");

        seletor.setFileFilter(
                new javax.swing.filechooser.FileNameExtensionFilter(
                        "Imagens JPG e PNG", "jpg", "jpeg", "png"));

        if (seletor.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }

        java.nio.file.Path destino = null;

        try {

            destino = java.nio.file.Path.of(
                    ImagemLivro.salvar(
                            seletor.getSelectedFile().toPath(),
                            id));

            boolean atualizado = dao.atualizarCapa(
                    id, destino.toString().replace('\\', '/'));

            if (!atualizado) {

                java.nio.file.Files.deleteIfExists(destino);

                JOptionPane.showMessageDialog(
                        this,
                        "Não foi possível atualizar o livro.");

                return;
            }

            carregarLivros();

            JOptionPane.showMessageDialog(
                    this,
                    "Capa salva com sucesso!");

        } catch (Exception ex) {

            if (destino != null) {
                try {
                    java.nio.file.Files.deleteIfExists(destino);
                } catch (java.io.IOException ignorado) {
                }
            }

            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao salvar capa: " +
                            ex.getMessage());
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new TelaLivros().setVisible(true);
        });
    }
}