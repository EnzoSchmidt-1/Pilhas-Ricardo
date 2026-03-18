public class PilhaSimples{
    private String[] pilha;

    public PilhaSimples(int tamanho){
        this.pilha = new String[tamanho]; 
    }

    /**
     * Metodo que verifica se a pilha esta cheia,
     * usado para evitar erros e não reutilizar codigo
     * @return false caso a lista contenha algum elemento, true ao contrario
     */
    private boolean estaCheia(){
        for(int i = 0; i < pilha.length; i++) {
            if(this.pilha[i] == null){
                return false;
            }
        }return true;
    }

    /**
     * Metodo que verifica se a pilha esta vazia,
     * usado para evitar erros e não reutilizar codigo
     * @return true se a lista esta vazia, false se ela possuir algum elemento
     */
    private boolean estaVazia(){
        for(int i = 0; i < pilha.length; i++) {
            if(this.pilha[i] != null){
                return false;
            }
        }System.out.println("A pilha esta vazia");
        return true;
    }

    /**
     * Metodo criado para não precisar reutilizar esse codigo sempre que a pilha seja mudada
     * @return true se for possivel retirar o elemento da pilha, ou seja caso ele esta no topo,
     * false se não for possivel retirar
     */
    private boolean retiravel(int indice){        
        for(int i = this.pilha.length - 1; i < indice ; i--) {
            if(this.pilha[i] != null){
               return false;
            }

        }return true;
        
    }


    public boolean adicionar(String adicionado){
        return true;
    }

}
