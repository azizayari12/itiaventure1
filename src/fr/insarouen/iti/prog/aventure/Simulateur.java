package fr.insarouen.iti.prog.aventure;

import java.util.Collection;
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFin;
import java.util.Scanner;
import fr.insarouen.iti.prog.aventure.elements.vivants.JoueurHumain;
import fr.insarouen.iti.prog.aventure.elements.Executable;



public class Simulateur{

    private EtatDuJeu etat = EtatDuJeu.ENCOURS;
    private Monde monde = null;
    private Collection<ConditionDeFin> conditionsDeFin= null;

    public Simulateur(Monde monde, Collection<ConditionDeFin> conditionsDeFin){
        this.monde = monde;
        this.conditionsDeFin = conditionsDeFin;
    }

    public EtatDuJeu executerUnTour(){
        if (this.etat.equals(EtatDuJeu.ENCOURS)){
            Scanner sc = null;
            String lOrdre = null;
            for (JoueurHumain unJoueurHumain : this.monde.getExecutables().stream().filter(elt -> elt instanceof JoueurHumain).map(elt -> (JoueurHumain) elt).toList()){
                System.out.println(unJoueurHumain.toString());
                System.out.print("Donnez un ordre :");
                sc = new Scanner(System.in);
                lOrdre = sc.nextLine();
                unJoueurHumain.setOrdre(lOrdre);
            }
            for (Executable unExecutable : this.monde.getExecutables()){
                try{
                    unExecutable.executer();
                } catch (ITIAventureException e){
                    e.printStackTrace();
                }
                
            }
            for (ConditionDeFin uneCondition : this.conditionsDeFin){
                if (uneCondition.verifierCondition() != EtatDuJeu.ENCOURS){
                    this.etat = uneCondition.verifierCondition();
                }
            }
            if(this.etat == EtatDuJeu.SUCCES){
                System.out.println("\nPartie terminée : Bravo, vous avez gagné!\n");
            }
            if(this.etat == EtatDuJeu.ECHEC){
                System.out.println("\nPartie terminée : Dommage, vous avez perdu!\n");
            }
        }
        return this.etat;
    }

    public void executerJusquALaFin(){
        while (this.etat.equals(EtatDuJeu.ENCOURS)){
            this.executerUnTour();
        }
    }
}