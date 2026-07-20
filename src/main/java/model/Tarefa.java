package model;

public class Tarefa implements ITarefa {
    private String titulo;
    private String descricao;
    private boolean concluida;
    
    public Tarefa(String titulo, String descricao) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.concluida = false;
    }
    
    @Override
    public void concluir() {
        this.concluida = true;
    }
    
    public String getTitulo() {
        return this.titulo;
    }
    
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    
    public String getDescricao() {
        return this.descricao;
    }
    
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    
    public boolean isConcluida() {
        return this.concluida;
    }

    public void setConcluida(boolean concluida) {
        this.concluida = concluida;
    }
    
    @Override
    public String toString() {
        String status;

        if (concluida) {
            status = "Concluída";
        } else {
            status = "Pendente";
        }

        return "Título: " + this.titulo +
               "\nDescrição: " + this.descricao +
               "\nStatus: " + status;

    }
}
