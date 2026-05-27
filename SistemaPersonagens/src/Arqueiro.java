/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Luana
 */
public class Arqueiro extends Personagem {

    private int precisao;

    public Arqueiro(String nome,
                    int nivel,
                    int vida,
                    int precisao) {

        super(nome, nivel, vida);

        this.precisao = precisao;
    }

    @Override
    public void atacar() {

        System.out.println(nome
                + " atirou uma flecha!");
    }
}