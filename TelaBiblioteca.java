import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class TelaBiblioteca extends JFrame {

    private JTextField txtCodigo;
    private JTextField txtTitulo;
    private JTextField txtAutor;
    private JTextField txtAno;
    private JTextField txtPesquisaTitulo;
    private JTextField txtUsuarioId;
    private JTextField txtUsuarioNome;
    private JTextField txtEmpCodigoLivro;
    private JTextField txtEmpIdUsuario;
    private JTable tabelaLivros;
    private DefaultTableModel modeloLivros;
    private JTable tabelaUsuarios;
    private DefaultTableModel modeloUsuarios;
    private JTable tabelaEmprestimos;
    private DefaultTableModel modeloEmprestimos;
    private Biblioteca biblioteca;
    private JLabel lblTotalLivros;
    private JLabel lblTotalUsuarios;
    private JLabel lblTotalEmprestimos;

    public TelaBiblioteca() {
        biblioteca = Biblioteca.carregar("biblioteca.dat");

        setTitle("Sistema Gerencial de Biblioteca");
        setSize(1200, 850);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel content = new JPanel(new BorderLayout(12, 12));
        content.setBorder(new EmptyBorder(12, 12, 12, 12));
        setContentPane(content);

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(28, 57, 110));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));
        JLabel lblHeader = new JLabel("Sistema Gerencial de Biblioteca");
        lblHeader.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblHeader.setForeground(Color.WHITE);
        headerPanel.add(lblHeader, BorderLayout.WEST);
        content.add(headerPanel, BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("SansSerif", Font.BOLD, 14));
        content.add(tabs, BorderLayout.CENTER);

        JPanel livrosPanel = new JPanel(new BorderLayout(12, 12));
        livrosPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        JPanel bookFormPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblCodigo = new JLabel("Código:");
        txtCodigo = new JTextField(12);
        JLabel lblTitulo = new JLabel("Título:");
        txtTitulo = new JTextField(12);
        JLabel lblAutor = new JLabel("Autor:");
        txtAutor = new JTextField(12);
        JLabel lblAno = new JLabel("Ano:");
        txtAno = new JTextField(8);

        gbc.gridx = 0;
        gbc.gridy = 0;
        bookFormPanel.add(lblCodigo, gbc);
        gbc.gridx = 1;
        bookFormPanel.add(txtCodigo, gbc);
        gbc.gridx = 2;
        bookFormPanel.add(lblTitulo, gbc);
        gbc.gridx = 3;
        bookFormPanel.add(txtTitulo, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        bookFormPanel.add(lblAutor, gbc);
        gbc.gridx = 1;
        bookFormPanel.add(txtAutor, gbc);
        gbc.gridx = 2;
        bookFormPanel.add(lblAno, gbc);
        gbc.gridx = 3;
        bookFormPanel.add(txtAno, gbc);

        JPanel bookBtnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        JButton btnCadastrarLivro = new JButton("Cadastrar Livro");
        JButton btnListarLivros = new JButton("Listar Livros");
        JButton btnLimparCampos = new JButton("Limpar");
        bookBtnPanel.add(btnCadastrarLivro);
        bookBtnPanel.add(btnListarLivros);
        bookBtnPanel.add(btnLimparCampos);

        JPanel livrosCadastroPanel = new JPanel(new BorderLayout(10, 10));
        livrosCadastroPanel.setBorder(BorderFactory.createTitledBorder("Cadastro de Livro"));
        livrosCadastroPanel.add(bookFormPanel, BorderLayout.CENTER);
        livrosCadastroPanel.add(bookBtnPanel, BorderLayout.SOUTH);
        livrosPanel.add(livrosCadastroPanel, BorderLayout.NORTH);

        modeloLivros = new DefaultTableModel(new Object[] {"Código", "Título", "Autor", "Ano"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelaLivros = new JTable(modeloLivros);
        tabelaLivros.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabelaLivros.setRowHeight(24);
        JScrollPane livrosScroll = new JScrollPane(tabelaLivros);

        JPanel searchPanel = new JPanel(new BorderLayout(10, 10));
        JLabel lblSearch = new JLabel("Pesquisar título:");
        txtPesquisaTitulo = new JTextField();
        JButton btnPesquisar = new JButton("Pesquisar");
        JButton btnRemoverLivro = new JButton("Remover");
        searchPanel.add(lblSearch, BorderLayout.WEST);
        searchPanel.add(txtPesquisaTitulo, BorderLayout.CENTER);
        JPanel searchButtonsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        searchButtonsPanel.add(btnPesquisar);
        searchButtonsPanel.add(btnRemoverLivro);
        searchPanel.add(searchButtonsPanel, BorderLayout.EAST);

        JPanel counterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        counterPanel.add(new JLabel("Total de livros:"));
        lblTotalLivros = new JLabel("0");
        lblTotalLivros.setFont(lblTotalLivros.getFont().deriveFont(Font.BOLD));
        counterPanel.add(lblTotalLivros);

        JPanel livrosTabelaPanel = new JPanel(new BorderLayout(10, 10));
        livrosTabelaPanel.add(livrosScroll, BorderLayout.CENTER);
        livrosTabelaPanel.add(searchPanel, BorderLayout.NORTH);
        livrosTabelaPanel.add(counterPanel, BorderLayout.SOUTH);
        livrosPanel.add(livrosTabelaPanel, BorderLayout.CENTER);

        tabs.addTab("Livros", livrosPanel);

        JPanel usuariosPanel = new JPanel(new BorderLayout(12, 12));
        usuariosPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        JPanel userFormPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc2 = new GridBagConstraints();
        gbc2.insets = new Insets(6, 6, 6, 6);
        gbc2.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblUsuarioId = new JLabel("ID:");
        txtUsuarioId = new JTextField(10);
        JLabel lblUsuarioNome = new JLabel("Nome:");
        txtUsuarioNome = new JTextField(12);

        gbc2.gridx = 0;
        gbc2.gridy = 0;
        userFormPanel.add(lblUsuarioId, gbc2);
        gbc2.gridx = 1;
        userFormPanel.add(txtUsuarioId, gbc2);

        gbc2.gridx = 0;
        gbc2.gridy = 1;
        userFormPanel.add(lblUsuarioNome, gbc2);
        gbc2.gridx = 1;
        userFormPanel.add(txtUsuarioNome, gbc2);

        JPanel userBtnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        JButton btnCadastrarUsuario = new JButton("Cadastrar");
        JButton btnListarUsuarios = new JButton("Listar");
        JButton btnRemoverUsuario = new JButton("Remover");
        userBtnPanel.add(btnCadastrarUsuario);
        userBtnPanel.add(btnListarUsuarios);
        userBtnPanel.add(btnRemoverUsuario);

        JPanel usuariosCadastroPanel = new JPanel(new BorderLayout(10, 10));
        usuariosCadastroPanel.setBorder(BorderFactory.createTitledBorder("Cadastro de Usuário"));
        usuariosCadastroPanel.add(userFormPanel, BorderLayout.CENTER);
        usuariosCadastroPanel.add(userBtnPanel, BorderLayout.SOUTH);
        usuariosPanel.add(usuariosCadastroPanel, BorderLayout.NORTH);

        modeloUsuarios = new DefaultTableModel(new Object[] {"ID", "Nome"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelaUsuarios = new JTable(modeloUsuarios);
        tabelaUsuarios.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabelaUsuarios.setRowHeight(24);
        JScrollPane usuariosScroll = new JScrollPane(tabelaUsuarios);

        JPanel userCounterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        userCounterPanel.add(new JLabel("Total de usuários:"));
        lblTotalUsuarios = new JLabel("0");
        lblTotalUsuarios.setFont(lblTotalUsuarios.getFont().deriveFont(Font.BOLD));
        userCounterPanel.add(lblTotalUsuarios);

        usuariosPanel.add(usuariosScroll, BorderLayout.CENTER);
        usuariosPanel.add(userCounterPanel, BorderLayout.SOUTH);

        tabs.addTab("Usuários", usuariosPanel);

        JPanel emprestimosPanel = new JPanel(new BorderLayout(12, 12));
        emprestimosPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        JPanel emprestimosFormPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc3 = new GridBagConstraints();
        gbc3.insets = new Insets(6, 6, 6, 6);
        gbc3.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblEmpCodigoLivro = new JLabel("Código do Livro:");
        txtEmpCodigoLivro = new JTextField(8);
        JLabel lblEmpIdUsuario = new JLabel("ID do Usuário:");
        txtEmpIdUsuario = new JTextField(8);

        gbc3.gridx = 0;
        gbc3.gridy = 0;
        emprestimosFormPanel.add(lblEmpCodigoLivro, gbc3);
        gbc3.gridx = 1;
        emprestimosFormPanel.add(txtEmpCodigoLivro, gbc3);
        gbc3.gridx = 2;
        emprestimosFormPanel.add(lblEmpIdUsuario, gbc3);
        gbc3.gridx = 3;
        emprestimosFormPanel.add(txtEmpIdUsuario, gbc3);

        JPanel emprestimosBtnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        JButton btnEmprestarLivro = new JButton("Emprestar");
        JButton btnDevolverLivro = new JButton("Devolver");
        JButton btnListarEmprestimos = new JButton("Listar Empréstimos");
        emprestimosBtnPanel.add(btnEmprestarLivro);
        emprestimosBtnPanel.add(btnDevolverLivro);
        emprestimosBtnPanel.add(btnListarEmprestimos);

        JPanel emprestimosCadastroPanel = new JPanel(new BorderLayout(10, 10));
        emprestimosCadastroPanel.setBorder(BorderFactory.createTitledBorder("Gerenciar Empréstimos"));
        emprestimosCadastroPanel.add(emprestimosFormPanel, BorderLayout.CENTER);
        emprestimosCadastroPanel.add(emprestimosBtnPanel, BorderLayout.SOUTH);
        emprestimosPanel.add(emprestimosCadastroPanel, BorderLayout.NORTH);

        modeloEmprestimos = new DefaultTableModel(new Object[] {"ID", "Livro", "Usuário", "Empréstimo", "Devolução", "Status"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelaEmprestimos = new JTable(modeloEmprestimos);
        tabelaEmprestimos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabelaEmprestimos.setRowHeight(24);
        JScrollPane emprestimosScroll = new JScrollPane(tabelaEmprestimos);

        JPanel emprestimosCounterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        emprestimosCounterPanel.add(new JLabel("Total de empréstimos ativos:"));
        lblTotalEmprestimos = new JLabel("0");
        lblTotalEmprestimos.setFont(lblTotalEmprestimos.getFont().deriveFont(Font.BOLD));
        emprestimosCounterPanel.add(lblTotalEmprestimos);

        emprestimosPanel.add(emprestimosScroll, BorderLayout.CENTER);
        emprestimosPanel.add(emprestimosCounterPanel, BorderLayout.SOUTH);

        tabs.addTab("Empréstimos", emprestimosPanel);

        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        footerPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 4));
        JLabel footerLabel = new JLabel("Use as abas para alternar entre livros, usuários e empréstimos.");
        footerLabel.setForeground(new Color(80, 80, 80));
        footerPanel.add(footerLabel);
        content.add(footerPanel, BorderLayout.SOUTH);

        // LISTENERS
        btnCadastrarLivro.addActionListener(e -> cadastrarLivro());
        btnListarLivros.addActionListener(e -> listarLivros());
        btnLimparCampos.addActionListener(e -> limparCampos());
        btnPesquisar.addActionListener(e -> pesquisarLivros());
        btnRemoverLivro.addActionListener(e -> removerLivroSelecionado());
        btnCadastrarUsuario.addActionListener(e -> cadastrarUsuario());
        btnListarUsuarios.addActionListener(e -> listarUsuarios());
        btnRemoverUsuario.addActionListener(e -> removerUsuarioSelecionado());
        btnEmprestarLivro.addActionListener(e -> emprestarLivro());
        btnDevolverLivro.addActionListener(e -> devolverLivroSelecionado());
        btnListarEmprestimos.addActionListener(e -> listarEmprestimos());

        txtCodigo.addActionListener(e -> txtTitulo.requestFocus());
        txtTitulo.addActionListener(e -> txtAutor.requestFocus());
        txtAutor.addActionListener(e -> txtAno.requestFocus());
        txtAno.addActionListener(e -> cadastrarLivro());
        txtPesquisaTitulo.addActionListener(e -> pesquisarLivros());
        txtUsuarioId.addActionListener(e -> txtUsuarioNome.requestFocus());
        txtUsuarioNome.addActionListener(e -> cadastrarUsuario());
        txtEmpCodigoLivro.addActionListener(e -> txtEmpIdUsuario.requestFocus());
        txtEmpIdUsuario.addActionListener(e -> emprestarLivro());

        listarLivros();
        listarUsuarios();
        atualizarContadores();
        setResizable(true);
    }

    private void cadastrarLivro() {
        try {
            int codigo = Integer.parseInt(txtCodigo.getText().trim());
            String titulo = txtTitulo.getText().trim();
            String autor = txtAutor.getText().trim();
            int ano = Integer.parseInt(txtAno.getText().trim());

            if (titulo.isEmpty() || autor.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Título e autor são obrigatórios.", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            for (Livro l : biblioteca.getLivros()) {
                if (l.getCodigo() == codigo) {
                    JOptionPane.showMessageDialog(this, "Código já existe.", "Erro", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            Livro livro = new Livro(codigo, titulo, autor, ano);
            biblioteca.adicionarLivro(livro);
            JOptionPane.showMessageDialog(this, "Livro cadastrado com sucesso!");
            salvarBiblioteca();
            limparCampos();
            listarLivros();
            atualizarContadores();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Código e ano devem ser números.", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cadastrarUsuario() {
        try {
            int id = Integer.parseInt(txtUsuarioId.getText().trim());
            String nome = txtUsuarioNome.getText().trim();

            if (nome.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nome é obrigatório.", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Usuario usuario = new Usuario(id, nome);
            boolean ok = biblioteca.cadastrarUsuario(usuario);
            if (!ok) {
                JOptionPane.showMessageDialog(this, "ID já existe.", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            JOptionPane.showMessageDialog(this, "Usuário cadastrado com sucesso!");
            salvarBiblioteca();
            limparCampos();
            listarUsuarios();
            atualizarContadores();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "ID deve ser número.", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void listarLivros() {
        atualizarTabelaLivros(biblioteca.getLivros());
    }

    private void listarUsuarios() {
        atualizarTabelaUsuarios(biblioteca.getUsuarios());
    }

    private void pesquisarLivros() {
        String termo = txtPesquisaTitulo.getText().trim();
        if (termo.isEmpty()) {
            listarLivros();
            return;
        }
        List<Livro> resultado = biblioteca.buscarPorTitulo(termo);
        atualizarTabelaLivros(resultado);
    }

    private void removerLivroSelecionado() {
        int linha = tabelaLivros.getSelectedRow();
        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um livro.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int codigo = Integer.parseInt(modeloLivros.getValueAt(linha, 0).toString());
        if (biblioteca.removerLivro(codigo)) {
            JOptionPane.showMessageDialog(this, "Livro removido com sucesso!");
            salvarBiblioteca();
            listarLivros();
            atualizarContadores();
        } else {
            JOptionPane.showMessageDialog(this, "Erro ao remover.", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void removerUsuarioSelecionado() {
        int linha = tabelaUsuarios.getSelectedRow();
        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um usuário.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = Integer.parseInt(modeloUsuarios.getValueAt(linha, 0).toString());
        if (biblioteca.getUsuarios().removeIf(u -> u.getId() == id)) {
            JOptionPane.showMessageDialog(this, "Usuário removido com sucesso!");
            salvarBiblioteca();
            listarUsuarios();
            atualizarContadores();
        } else {
            JOptionPane.showMessageDialog(this, "Erro ao remover.", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limparCampos() {
        txtCodigo.setText("");
        txtTitulo.setText("");
        txtAutor.setText("");
        txtAno.setText("");
        txtPesquisaTitulo.setText("");
        txtUsuarioId.setText("");
        txtUsuarioNome.setText("");
        txtEmpCodigoLivro.setText("");
        txtEmpIdUsuario.setText("");
        txtCodigo.requestFocus();
    }

    private void listarEmprestimos() {
        atualizarTabelaEmprestimos(biblioteca.getEmprestimos());
    }

    private void emprestarLivro() {
        try {
            int codigoLivro = Integer.parseInt(txtEmpCodigoLivro.getText().trim());
            int idUsuario = Integer.parseInt(txtEmpIdUsuario.getText().trim());

            if (biblioteca.getLivros().stream().noneMatch(l -> l.getCodigo() == codigoLivro)) {
                JOptionPane.showMessageDialog(this, "Livro não encontrado.", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (biblioteca.getUsuarios().stream().noneMatch(u -> u.getId() == idUsuario)) {
                JOptionPane.showMessageDialog(this, "Usuário não encontrado.", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (biblioteca.emprestarLivro(codigoLivro, idUsuario)) {
                JOptionPane.showMessageDialog(this, "Empréstimo registrado com sucesso!");
                salvarBiblioteca();
                limparCampos();
                listarEmprestimos();
                atualizarContadores();
            } else {
                JOptionPane.showMessageDialog(this, "Livro já está emprestado.", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Código do livro e ID do usuário devem ser números.", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void devolverLivroSelecionado() {
        int linha = tabelaEmprestimos.getSelectedRow();
        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um empréstimo.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int idEmprestimo = Integer.parseInt(modeloEmprestimos.getValueAt(linha, 0).toString());
        if (biblioteca.devolverLivro(idEmprestimo)) {
            JOptionPane.showMessageDialog(this, "Devolução realizada com sucesso!");
            salvarBiblioteca();
            listarEmprestimos();
            atualizarContadores();
        } else {
            JOptionPane.showMessageDialog(this, "O empréstimo já foi devolvido ou não foi encontrado.", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void atualizarTabelaEmprestimos(List<Emprestimo> emprestimos) {
        modeloEmprestimos.setRowCount(0);
        for (Emprestimo e : emprestimos) {
            String usuarioNome = biblioteca.getUsuarios().stream()
                    .filter(u -> u.getId() == e.getIdUsuario())
                    .map(Usuario::getNome)
                    .findFirst()
                    .orElse("Desconhecido");
            modeloEmprestimos.addRow(new Object[] {
                    e.getId(),
                    e.getCodigoLivro(),
                    usuarioNome,
                    e.getDataEmprestimo(),
                    e.getDataDevolucao() != null ? e.getDataDevolucao() : "-",
                    e.isAtivo() ? "Ativo" : "Devolvido"
            });
        }
        lblTotalEmprestimos.setText(String.valueOf(biblioteca.getEmprestimosAtivos().size()));
    }

    private void atualizarTabelaLivros(List<Livro> livros) {
        modeloLivros.setRowCount(0);
        for (Livro livro : livros) {
            modeloLivros.addRow(new Object[] {livro.getCodigo(), livro.getTitulo(), livro.getAutor(), livro.getAno()});
        }
        lblTotalLivros.setText(String.valueOf(biblioteca.getQuantidade()));
    }

    private void atualizarTabelaUsuarios(List<Usuario> usuarios) {
        modeloUsuarios.setRowCount(0);
        for (Usuario usuario : usuarios) {
            modeloUsuarios.addRow(new Object[] {usuario.getId(), usuario.getNome()});
        }
        lblTotalUsuarios.setText(String.valueOf(usuarios.size()));
    }

    private void atualizarContadores() {
        lblTotalLivros.setText(String.valueOf(biblioteca.getQuantidade()));
        lblTotalUsuarios.setText(String.valueOf(biblioteca.getUsuarios().size()));
    }

    private void salvarBiblioteca() {
        biblioteca.salvar("biblioteca.dat");
    }
}
