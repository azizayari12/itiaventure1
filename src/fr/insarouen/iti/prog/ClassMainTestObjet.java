package fr.insarouen.iti.prog;

import fr.insarouen.iti.prog.aventure.elements.objets.Objet;

import fr.insarouen.iti.prog.aventure.elements.Entite;

import fr.insarouen.iti.prog.aventure.Monde;


public class ClassMainTestObjet{

    public static void main(String[] args) {

        Monde monde1= new Monde("monde1");

        Objet objet1 = new Objet("objet1",monde1);


        System.out.println(objet1.estDeplacable());

    }

}