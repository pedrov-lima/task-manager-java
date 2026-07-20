# Gerenciador de Tarefas (Task Manager)

Projeto desenvolvido para a entrega do Módulo Inicial do Curso de Java. O objetivo principal foi aplicar conceitos de Orientação a Objetos e estruturar o projeto seguindo o conteúdo visto no módulo, como os pilares de POO, tratamento de exceções, estrutura de console e organização de pacotes.

## Tecnologias e Conceitos Utilizados
* **Linguagem:** Java (versão 17 ou superior)
* **Gerenciador de Dependências:** Maven
* **Padrão Arquitetural:** MVC (Separação entre dados, regras de negócio e interface)
* **Tratamento de Erros:** Exceções personalizadas para listas vazias e tarefas não encontradas.

## Estrutura do Projeto (MVC)
O código está organizado dentro do pacote principal `src/main/java/` da seguinte forma:
* `model/`: Classes que representam os dados e contratos (`Tarefa`, `TarefaPrioritaria`, `ITarefa`).
* `controller/`: Classe `TaskManager`, responsável por gerenciar a lógica da lista de tarefas.
* `app/`: Classe `Main`, que atua como a View rodando o menu interativo via console.
* `exceptions/`: Exceções customizadas para tratamento de erros.

## Como Executar no NetBeans

1. Abra o **NetBeans**.
2. Vá em `Arquivo` > `Abrir Projeto` e selecione a pasta deste projeto.
3. Abra a classe **`Main.java`** (localizada dentro do pacote `app`).
4. Clique com o **botão direito** dentro do código da `Main.java` e selecione **Executar Arquivo** (ou pressione `Shift + F6`).

---
Desenvolvido por [Pedro Victor](https://github.com/pedrov-lima)
