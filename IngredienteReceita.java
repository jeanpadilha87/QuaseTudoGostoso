public class IngredienteReceita {
    private int id;
    private Receita receita;
    private Ingrediente ingrediente;
    private double quantidade;

    public IngredienteReceita(int id, Receita receita, Ingrediente ingrediente, double quantidade) {
        this.id = id;
        this.receita = receita;
        this.ingrediente = ingrediente;
        this.quantidade = quantidade;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Receita getReceita() { return receita; }
    public void setReceita(Receita receita) { this.receita = receita; }

    public Ingrediente getIngrediente() { return ingrediente; }
    public void setIngrediente(Ingrediente ingrediente) { this.ingrediente = ingrediente; }

    public double getQuantidade() { return quantidade; }
    public void setQuantidade(double quantidade) { this.quantidade = quantidade; }
}