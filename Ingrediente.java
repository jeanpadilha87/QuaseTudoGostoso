public class Ingrediente {
    private int idIngrediente;
    private String nome;

    public Ingrediente(int idIngrediente, String nome) {
        this.idIngrediente = idIngrediente;
        this.nome = nome;
    }

    public int getIdIngrediente() { return idIngrediente; }
    public void setIdIngrediente(int idIngrediente) { this.idIngrediente = idIngrediente; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
}