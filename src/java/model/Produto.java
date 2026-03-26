/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author aluno
 */
public class Produto {
    private String descricao;
    private double preco;
    private int qtde;

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) throws Exception {
        if(preco>0)
            this.preco = preco;
        else
            throw new Exception("Preço inválido");
    }
    
    public void setPreco(String preco) throws Exception {
        this.setPreco(Double.parseDouble(preco));
    }
    
    public int getQtde() {
        return qtde;
    }

    public void setQtde(int qtde) throws Exception {
        if(qtde>0)
            this.qtde = qtde;
        else
            throw new Exception("Quantidade inválida");
    }
    
    public void setQtde(String qtde) throws Exception {
        this.setQtde(Integer.parseInt(qtde));
    }
}
