/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javaapplication6;

/**
 *
 * @author aluno.saolucas
 */
public class JavaApplication6 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    Produto objproduto = new Produto();
    objproduto.setnome("buxa");
    objproduto.setpreco(67);
    System.out.println("Nome do produto: " + objproduto.getnome());
    System.out.println("Valor do produto: " + objproduto.getpreço());
    

    
    }
    
}
