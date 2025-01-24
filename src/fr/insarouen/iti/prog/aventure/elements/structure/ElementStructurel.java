package fr.insarouen.iti.prog.aventure.elements.structure;


import fr.insarouen.iti.prog.aventure.elements.Entite;

import fr.insarouen.iti.prog.aventure.Monde;


public class ElementStructurel extends Entite{

    public ElementStructurel(String nom, Monde monde){

        super(nom,monde);
    }

    public String toString(){

        return String.format("%s",super.toString());
    }
}