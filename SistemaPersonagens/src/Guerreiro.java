/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Luana
 */
public class Guerreiro extends Personagem {

    private int forca;

    public Guerreiro(String nome,
                     int nivel,
                     int vida,
                     int forca) {

        super(nome, nivel, vida);

        this.forca = forca;
    }

    @Override
    public void atacar() {

        System.out.println(nome
                + " atacou com espada!");
    }
}