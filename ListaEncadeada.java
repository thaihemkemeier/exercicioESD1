public class ListaEncadeada {

    No inicio;
    No fim;

    public ListaEncadeada() {
        this.inicio = null;
        this.fim = null;        
    }

    public void inserirInicio(int valor) {
        No novoNo = new No(valor);
        if (estaVazia()){
            inicio = novoNo;
            fim = novoNo;
        } else {
            novoNo.proximo = inicio;
            inicio.anterior = novoNo;
            inicio = novoNo;
        }
    }

    public void inserirFim(int valor) {
        No novoNo = new No(valor);
        if (estaVazia()){
            inicio = novoNo;
            fim = novoNo;
        }
        else {
            novoNo.anterior = fim;
            fim.proximo = novoNo;
            fim = novoNo;
        }
    }

    public void inserirApos(int valorProcurado, int valorInserido) {
        No atual = buscar(valorProcurado);
        if (atual == null){
            System.out.println("Valor " + valorProcurado + " não encontrado.");
            return;
        }
        No novoNo = new No(valorInserido);
        novoNo.proximo = atual.proximo;
        novoNo.anterior = atual;
        if (atual.proximo != null){
            atual.proximo.anterior = novoNo;
        } 
        else {
            fim = novoNo;
        }
        atual.proximo = novoNo;
    }

    public No buscar(int valor) {
        No atual = inicio;
        while (atual != null){
            if (atual.valor == valor){
                return atual;
            }
            atual = atual.proximo;
        }
        return nulll;
     }

    public void removerInicio() {
        if (estaVazia()){
            System.out.println("Não é possível remover.");
            return;
        }
        if (inicio == fim){ 
            inicio = null;
            fim = null;
        } 
        else{
            inicio = inicio.proximo;
            inicio.anterior = null;
        }
    }

    public void removerFim() {
        if (estaVazia()){
            System.out.println("Não é possível remover.");
            return;
        }
        if (inicio == fim){
            inicio = null;
            fim = null;
        } 
        else{
            fim = fim.anterior;
            fim.proximo = null;
        }
    }

    public void remover(int valor) {
        if (estaVazia()){
            System.out.println("Não é possível remover.");
            return;
        }
        No remover = buscar(valor);
        if (remover == null){
            System.out.println("Valor " + valor + " não encontrado");
            return;
        }
        if (remover == inicio){
            removerInicio();
            return;
        }
        if (remover == fim){
            removerFim();
            return;
        }
        remover.anterior.proximo = remover.proximo;
        remover.proximo.anterior = remover.anterior;
    }

    public boolean estaVazia() { return inicio == null; }

    public int tamanho() { 
        int contador = 0;
        No atual = inicio;
        while (atual != null){
            contador++;
            atual = atual.proximo;
        }
        return contador;
    }
}