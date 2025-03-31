package fr.insarouen.iti.prog.aventure;

import java.util.Collection;
import fr.insarouen.iti.prog.aventure.Monde;



public class Simulateur{

    private EtatDuJeu etat = EtatDuJeu.ENCOURS;
    private Monde monde = null;
    private Collection<ConditionDeFin> conditionsDeFin= null;

    public Simulateur(Monde monde, Collection<ConditionDeFin> conditionsDeFin){
        this.monde = monde;
        this.condtionsDeFin = conditionsDeFin;
    }

    public EtatDuJeu executerUnTour(){
        if (this.etat == EtatDuJeu.ENCOURS){
            
        }else{
            return this.etat;
        }
    }

    public void executerJusquALaFin(){

    }



}