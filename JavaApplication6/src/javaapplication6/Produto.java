package javaapplication6;

public class Produto {
    private String nome;
    private int preco;
    
     public String getnome(){
        return nome;
    } 
    public int getpreço(){
        return preco;
    }
    public void setnome(String nome){
     this.nome = nome;
    }
    
    public void setpreco(int preco){
     this.preco = preco;
    }

}
