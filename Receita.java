import java.util.List;

public class Receita {
    private int idReceita;
    private String titulo;
    private String descricao;
    private byte[] imagem;

    private Usuario usuario;
    private List<IngredienteReceita> ingredientes;
    private List<Comentario> comentarios;

    public Receita(int idReceita, String titulo, String descricao, Usuario usuario) {
        this.idReceita = idReceita;
        this.titulo = titulo;
        this.descricao = descricao;
        this.usuario = usuario;
    }

    public int getIdReceita() { return idReceita; }
    public void setIdReceita(int idReceita) { this.idReceita = idReceita; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public byte[] getImagem() { return imagem; }
    public void setImagem(byte[] imagem) { this.imagem = imagem; }

    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }

    public List<IngredienteReceita> getIngredientes() { return ingredientes; }
    public void setIngredientes(List<IngredienteReceita> ingredientes) { this.ingredientes = ingredientes; }

    public List<Comentario> getComentarios() { return comentarios; }
    public void setComentarios(List<Comentario> comentarios) { this.comentarios = comentarios; }
}