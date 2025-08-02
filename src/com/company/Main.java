package com.company;

public class Main {

    public static void main(String[] args) {
	// Controle de fluxo de decisão: if, else if, else.

        int idade = 12;

        if (idade < 18) {
            System.out.println("Menor de idade");
        } else if (idade >= 18 && idade < 65){
            System.out.println("Adulto");
        } else{
            System.out.println("Idoso");
        }
    }

}
