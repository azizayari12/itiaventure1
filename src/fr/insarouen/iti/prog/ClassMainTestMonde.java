package fr.insarouen.iti.prog;


import fr.insarouen.iti.prog.aventure.elements.Entite;


import fr.insarouen.iti.prog.aventure.Monde;


public class ClassMainTestMonde{

    public static void main(String[] args) {

        Monde monde = new Monde("Monde1");

        Entite entite1 = new Entite("entite1",monde);

        Entite entite2 = new Entite("entite2",monde);


        System.out.println(monde.getNom());
        System.out.println(monde.getEntite("entite1"));
        System.out.println(monde);

    }

}