package fr.insarouen.iti.prog;


import fr.insarouen.iti.prog.aventure.elements.Entite;


import fr.insarouen.iti.prog.aventure.Monde;


public class ClassMainTestEntite {

    public static void main(String[] args) {

        Monde monde = new Monde("Monde1");

        Entite entite1 = new Entite("entite1",monde);

        entite1.getMonde();
        entite1.getNom();
        Entite entite2 = new Entite("entite2",monde);

        System.out.println(entite1.getNom());
        System.out.println(entite1.getMonde());
        System.out.println(entite1.equals(entite2));
        System.out.println(entite1);

    }

}
