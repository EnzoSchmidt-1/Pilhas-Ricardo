public class PilhaDinamica{
    private int tamanho;
    private No inicio;

    public PilhaDinamica(){
        this.tamanho = 0;
        this.inicio = null;
    }

    /**
     * Metodo que adiciona um objeto ao topo da lista,
     * praticamente identico ao implementado na listaDinamica 
     * @param elemento O elemento que sera adicionado à pilha
     * @return true se a operação foi um sucesso
     */
    public boolean adicionarPilha(String elemento) {
        No novo = new No(elemento);

        if (inicio == null){
            inicio = novo;
        } else {
            No atual = inicio;

            while (atual.prox != null){
                atual = atual.prox;
            }
            atual.prox = novo;
        }
        tamanho++;
        return true;
    }
    
    /**
     * Exibe todos os elementos contidos dentro da pilha,
     * tambem é muito parecido com o da listaDinamica
     */
    public void exibirElementos() {
        No atual = inicio;
        int i = 0;

        while (atual != null){
            if (atual.valor !=null) {
                System.out.println("[" + i + "]" + atual.valor);
                atual = atual.prox;
                i++;
            }

        }
        if (tamanho == 0){
            System.out.println("A Pilha está vazia ");
        }
    }

    /**
     * Função mais alterada da pilha, Remove o objeto contido no topo da pilha
     * @return true se a operação foi um sucesso, false se houve um problema
     */
    public boolean removerPilha() {
        No atual = inicio;
        No anterior = null;

        do{
            if (atual == null) {
                anterior.valor = null;
                return true;
            }
            anterior = atual;
            atual = atual.prox;

        }while(anterior != null);

        return false;
    }


}
