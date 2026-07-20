package model;

public class TarefaPrioritaria extends Tarefa {
    private String prioridade;
    
    public TarefaPrioritaria(String titulo, String descricao, String prioridade){
        super(titulo, descricao);
        this.prioridade = prioridade;

    }
    
    public String getPrioridade() {
        return this.prioridade;
    }
    
    public void setPrioridade(String prioridade) {
        this.prioridade = prioridade;
    }
    
    @Override
    public String toString() {
        return super.toString() +
                 "\nPrioridade: " + this.prioridade;
    }
        
}
