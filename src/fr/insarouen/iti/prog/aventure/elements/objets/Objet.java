package fr.insarouen.iti.prog.aventure.objets;

import fr.insarouen.iti.prog.aventure.Monde;

import fr.insarouen.iti.prog.aventure.elements.Entite;

public class Objet extends Entite {


    public Objet(String nom, Monde monde){

        super(nom,monde);
    }

    public boolean estDeplacable(){
        return false; 
    }

    public String toString(){
        
        return String.format("%s",super.toString());
    }



}