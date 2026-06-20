import java.io.Serializable;
import java.time.LocalDate;

public class Emprestimo implements Serializable {

    private static final long serialVersionUID = 1L;

    private int id;
    private int codigoLivro;
    private int idUsuario;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucao;

    public Emprestimo(int id, int codigoLivro, int idUsuario, LocalDate dataEmprestimo) {
        this.id = id;
        this.codigoLivro = codigoLivro;
        this.idUsuario = idUsuario;
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucao = null;
    }

    public int getId() {
        return id;
    }

    public int getCodigoLivro() {
        return codigoLivro;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }

    public void setDataDevolucao(LocalDate dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    }

    public boolean isAtivo() {
        return dataDevolucao == null;
    }

    @Override
    public String toString() {
        return id + " - Livro " + codigoLivro + " | Usuário " + idUsuario + " | " + dataEmprestimo
                + (dataDevolucao != null ? " → " + dataDevolucao : " (Ativo)");
    }
}
