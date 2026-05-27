/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Luana
 */
public class Mago extends Personagem {

    private int mana;

    public Mago(String nome,
                int nivel,
                int vida,
                int mana) {

        super(nome, nivel, vida);

        this.mana = mana;
    }

    @Override
    public void atacar() {

        System.out.println(nome
                + " lançou bola de fogo!");
    }
}
