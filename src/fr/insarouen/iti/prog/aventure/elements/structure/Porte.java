package fr.insarouen.iti.prog.aventure.elements.structure;

import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.EntiteDejaDansUnAutreMondeException;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.Etat;

import fr.insarouen.iti.prog.aventure.elements.objets.Objet;

import fr.insarouen.iti.prog.aventure.elements.Activable;


import fr.insarouen.iti.prog.aventure.elements.ActivationImpossibleAvecObjetException;

import fr.insarouen.iti.prog.aventure.elements.ActivationImpossibleException;




public class Porte extends ElementStructurel implements Activable{

    private Piece pieceA;
    private Piece pieceB;
    private Etat etat = Etat.FERME;

    public Porte(String nom, Monde m, Piece pieceA, Piece pieceB) throws NomDEntiteDejaUtiliseDansLeMondeException,EntiteDejaDansUnAutreMondeException{
        super(nom,m);
        this.pieceA=pieceA;
        this.pieceB=pieceB;
        this.pieceA.addPorte(this);
        this.pieceB.addPorte(this);
    }

    public Piece getPieceAutreCote(Piece piece){
        if (piece.getNom().equals(this.pieceA.getNom())){
            return this.pieceB;
        }else {
            return this.pieceA;
        }
    }

    @Override 
    public boolean activableAvec(Objet objet){
        return false;
    }

    public void activer() throws ActivationImpossibleException{ 
       this.etat= Etat.OUVERT;
    }

    public void activerAvec(Objet objet) throws ActivationImpossibleAvecObjetException,ActivationImpossibleException{
        throw new ActivationImpossibleAvecObjetException("impossible d'activer la porte avec un objet");
    }


    public Etat getEtat(){
        return this.etat;
    }
 
}

