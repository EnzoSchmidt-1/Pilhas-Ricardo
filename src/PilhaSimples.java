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
            if(this.pilha[i] != null ){
                return false;
            }
        }
        return true;
    }

    /**
     * Metodo criado para não precisar reutilizar esse codigo sempre que a pilha seja mudada
     * @return -1 se a lista esta vazia, i - 1, se o i for nulo assim retornando o ultimo elemento 
     * que não for nulo e -2 se ele não entrar no for() 
     */
    private int retiravel(){   
        for(int i = 0; i <= this.pilha.length ; i++) {
            if(estaVazia()){
                return -1;
            }
            if (this.pilha[i] == null ) {
                return i - 1;
            }
            if(estaCheia()) {
                return this.pilha.length -1;
            }

        } return -2;
        
    }

    /**
     * Adiciona um elemento no topo da pilha
     * @param adicionado elemento que vai ser adicionado à pilha 
     * @return true se o elemento for adicionado com sucesso,
     * false se ele não for capaz de adicionar
     */
    public boolean adicionarElemento(String adicionado){    
        if (!estaCheia()) {
            this.pilha[retiravel() + 1] = adicionado;
            return true;
        
        }System.out.println("Não foi possivel adicionar " + adicionado);
        return false;
    }
    /**
     * Remove o elemento da pilha localizado no topo dela
     * @return true se o elemento for removido com sucesso,
     * false se o elemento não for adicionado com sucesso
     */
    public boolean removerDoTopo(){
        if (!estaVazia()) {
            this.pilha[retiravel()] = null;
            return true;
        }
        return false;
    }

    /**
     * Localiza um elemento desejado na pilha
     * @param elemento O elemento a ser localizado na Pilha
     * @return o indice do elemento desejado ou -1 no caso dele não ser achado 
     */
    public int LocalizarNaPilha(String elemento){
        for (int i = this.pilha.length-1; 0 < i; i--) {
            if (this.pilha[i] == elemento) {
                return i;
            }
        }
        
        return -1;
    }

    /**
     * Demonstra no terminal todos os elementos da pilha
     */
    public void exibirElementos(){
        for (int i = 0; i < this.pilha.length; i++) {
            if (pilha[i] !=null) {
                System.out.println("["+i+"] " + this.pilha[i]);
            }
            
        }
    }
}

