package ex09;

public class Produto {

    private final String codigo;
    private String descricao;
    private double preco;
    private int quantidade;

    public Produto(String codigo,String descricao,double preco,int quantidade){
        this.codigo = codigo;
        this.descricao = descricao;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public String getDescricao(){
        return descricao;
    }

    public double getPreco(){
        return preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void adicionarEstoque(int quantidade){
        this.quantidade+= quantidade;
        System.out.println("Foi adicionado -> " + quantidade + " ao produto -> " + getDescricao());
    }

    public void removerEstoque(int quantidade){
        if(this.quantidade>= quantidade){
            this.quantidade -= quantidade;
            System.out.println("Foi removido -> " + quantidade + " ao produto -> " + getDescricao());
        }else{
            System.out.println("Estoque insufciente -->" + this.quantidade);
        }
    }
}
