package fr.insarouen.iti.prog.aventure.conditions;


import fr.insarouen.iti.prog.aventure.elements.vivants.Vivant;
import fr.insarouen.iti.prog.aventure.EtatDuJeu;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;




public class ConditionDeFinVivantDansPieceEtPossedeObjets extends ConditionDeFin {


    private Vivant vivant;

    private Objet[] objets;

    private Piece piece;


    public ConditionDeFinVivantDansPieceEtPossedeObjets(EtatDuJeu etat, Vivant vivant, Piece piece, Objet ...objets){

    
        super(etat);
        this.vivant=vivant;
        this.piece=piece;
        this.objets=objets;


    }

    @Override
    public EtatDuJeu verifierCondition(){

        boolean conditionVerifiee=true;
        for (Objet o:this.objets){
            if(!(this.vivant.possede(o))){
                conditionVerifiee=false;
            }
        }
        if (conditionVerifiee && this.piece.contientVivant(this.vivant)){
            return this.getEtatConditionDeFin();
        }else {
            return EtatDuJeu.ENCOURS;
        }

    }


    
}