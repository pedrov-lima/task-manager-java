package controller;

import java.util.ArrayList;
import model.Tarefa;
import exceptions.ListaVaziaException;
import exceptions.TarefaNaoEncontradaException;

public class TaskManager {
    private ArrayList<Tarefa> tarefas;
    
    public TaskManager() {
        this.tarefas = new ArrayList<>();
    }
    
    public void adicionarTarefa(Tarefa tarefa) {
        this.tarefas.add(tarefa);
    }
    
    public void listarTarefas() throws ListaVaziaException {
        if(this.tarefas.isEmpty()){  
            throw new ListaVaziaException("Lista vazia");
        }
        
        for(int i = 0; i < this.tarefas.size(); i++){
            System.out.println("Código: " + i);
            System.out.println(this.tarefas.get(i));
            System.out.println();
        }
    }
    
    public void concluirTarefa(int indice) throws TarefaNaoEncontradaException {
        if(indice < 0 || indice >= this.tarefas.size()) {
            throw new TarefaNaoEncontradaException("Tarefa não encontrada.");
        }
        
        this.tarefas.get(indice).concluir();            
        
    }
        
    public void removerTarefa(int indice) throws TarefaNaoEncontradaException {
        if(indice < 0 || indice >= this.tarefas.size()) {
            throw new TarefaNaoEncontradaException("Tarefa não encontrada.");
        }
        
        this.tarefas.remove(indice);
    }    
}
