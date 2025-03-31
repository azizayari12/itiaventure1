package fr.insarouen.iti.prog.aventure.conditions;

import fr.insarouen.iti.prog.aventure.EtatDuJeu;

import java.io.Serializable;

public abstract class ConditionDeFin implements Serializable{


    private EtatDuJeu etat;


    public ConditionDeFin(EtatDuJeu etat){

    
        this.etat=etat;

    }

    public EtatDuJeu getEtatConditionDeFin(){
        return this.etat;
    }

    public abstract EtatDuJeu verifierCondition();


    
}