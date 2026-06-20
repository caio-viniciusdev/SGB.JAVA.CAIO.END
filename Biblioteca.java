import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class Biblioteca implements Serializable {

    private static final long serialVersionUID = 1L;

    private ArrayList<Livro> livros;
    private ArrayList<Usuario> usuarios;
    private ArrayList<Emprestimo> emprestimos;

    public Biblioteca() {
        livros = new ArrayList<>();
        usuarios = new ArrayList<>();
        emprestimos = new ArrayList<>();
    }

    public void adicionarLivro(Livro livro) {
        livros.add(livro);
    }

    public boolean cadastrarUsuario(Usuario usuario) {
        for (Usuario u : usuarios) {
            if (u.getId() == usuario.getId()) {
                return false;
            }
        }
        usuarios.add(usuario);
        return true;
    }

    public boolean removerLivro(int codigo) {
        return livros.removeIf(l -> l.getCodigo() == codigo);
    }

    public ArrayList<Livro> getLivros() {
        return livros;
    }

    public ArrayList<Usuario> getUsuarios() {
        return usuarios;
    }

    public ArrayList<Livro> buscarPorTitulo(String titulo) {
        ArrayList<Livro> res = new ArrayList<>();
        for (Livro l : livros) {
            if (l.getTitulo().toLowerCase().contains(titulo.toLowerCase())) {
                res.add(l);
            }
        }
        return res;
    }

    public int getQuantidade() {
        return livros.size();
    }

    public boolean emprestarLivro(int codigoLivro, int idUsuario) {
        for (Emprestimo e : emprestimos) {
            if (e.getCodigoLivro() == codigoLivro && e.isAtivo()) {
                return false; // Livro já emprestado
            }
        }
        
        int novoId = emprestimos.isEmpty() ? 1 : emprestimos.get(emprestimos.size() - 1).getId() + 1;
        Emprestimo emp = new Emprestimo(novoId, codigoLivro, idUsuario, LocalDate.now());
        emprestimos.add(emp);
        return true;
    }

    public boolean devolverLivro(int idEmprestimo) {
        for (Emprestimo e : emprestimos) {
            if (e.getId() == idEmprestimo && e.isAtivo()) {
                e.setDataDevolucao(LocalDate.now());
                return true;
            }
        }
        return false;
    }

    public ArrayList<Emprestimo> getEmprestimos() {
        return emprestimos;
    }

    public ArrayList<Emprestimo> getEmprestimosAtivos() {
        ArrayList<Emprestimo> ativos = new ArrayList<>();
        for (Emprestimo e : emprestimos) {
            if (e.isAtivo()) {
                ativos.add(e);
            }
        }
        return ativos;
    }

    public boolean salvar(String path) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(path))) {
            oos.writeObject(this);
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static Biblioteca carregar(String path) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(path))) {
            Object obj = ois.readObject();
            if (obj instanceof Biblioteca) return (Biblioteca) obj;
        } catch (Exception e) {
            // ignore and return new
        }
        return new Biblioteca();
    }
}