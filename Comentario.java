import java.time.LocalDateTime;

public class Comentario {
    private int idComentario;
    private String texto;
    private int nota;
    private LocalDateTime dataComentario;

    private Usuario usuario;
    private Receita receita;

    public Comentario(int idComentario, String texto, int nota, Usuario usuario, Receita receita) {
        this.idComentario = idComentario;
        this.texto = texto;
        this.nota = nota;
        this.usuario = usuario;
        this.receita = receita;
        this.dataComentario = LocalDateTime.now();
    }

    public int getIdComentario() { return idComentario; }
    public void setIdComentario(int idComentario) { this.idComentario = idComentario; }

    public String getTexto() { return texto; }
    public void setTexto(String texto) { this.texto = texto; }

    public int getNota() { return nota; }
    public void setNota(int nota) { this.nota = nota; }

    public LocalDateTime getDataComentario() { return dataComentario; }
    public void setDataComentario(LocalDateTime dataComentario) { this.dataComentario = dataComentario; }

    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }

    public Receita getReceita() { return receita; }
    public void setReceita(Receita receita) { this.receita = receita; }
}
