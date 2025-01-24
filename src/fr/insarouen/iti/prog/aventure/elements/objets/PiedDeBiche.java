package fr.insarouen.iti.prog.aventure.objets;

import fr.insarouen.iti.prog.aventure.Monde;

public class PiedDeBiche extends Objet{

    public PiedDeBiche(String nom, Monde monde){
        super(nom,monde);
        
    }

    public boolean estDeplacable(){
        return true;
    }

}