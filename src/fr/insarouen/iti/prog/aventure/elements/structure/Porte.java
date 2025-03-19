package fr.insarouen.iti.prog.aventure.elements.structure;

import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.EntiteDejaDansUnAutreMondeException;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.Etat;

import fr.insarouen.iti.prog.aventure.elements.objets.Objet;

import fr.insarouen.iti.prog.aventure.elements.Activable;

import fr.insarouen.iti.prog.aventure.elements.objets.PiedDeBiche;

import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Serrure;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Cle;

import fr.insarouen.iti.prog.aventure.elements.ActivationImpossibleAvecObjetException;

import fr.insarouen.iti.prog.aventure.elements.ActivationImpossibleException;




public class Porte extends ElementStructurel implements Activable{

    private Piece pieceA;
    private Piece pieceB;
    private Etat etat = Etat.FERME;
    private Serrure serrure = null;

    public Porte(String nom, Monde m, Piece pieceA, Piece pieceB) throws NomDEntiteDejaUtiliseDansLeMondeException,EntiteDejaDansUnAutreMondeException{
        super(nom,m);
        this.pieceA=pieceA;
        this.pieceB=pieceB;
        this.pieceA.addPorte(this);
        this.pieceB.addPorte(this);
    }

    public Porte(String nom,Monde m,Serrure serrure,Piece pieceA,Piece pieceB) throws NomDEntiteDejaUtiliseDansLeMondeException, EntiteDejaDansUnAutreMondeException{
        this(nom,m,pieceA,pieceB);
        this.serrure = serrure;
        if (this.serrure.getEtat() == Etat.VERROUILLE){
            this.etat = etat.VERROUILLE;
        }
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
        if (this.serrure != null){
            if (objet instanceof PiedDeBiche pdb){
                if (this.etat == Etat.VERROUILLE){
                    return true;
                }
            }
            if (this.serrure.activableAvec(objet)){
                return true;
            }
        }
        return false;
    }

    public void activer() throws ActivationImpossibleException{ 
       if (this.getEtat() == Etat.FERME){
            this.etat = Etat.OUVERT;
       }else{
            if (this.getEtat() == Etat.OUVERT){
                this.etat = Etat.FERME;                
            }else{
                throw new ActivationImpossibleException("la porte ne peut pas etre activée quand la porte est verouillée");
            }
       }
    }

    public void activerAvec(Objet objet) throws ActivationImpossibleAvecObjetException,ActivationImpossibleException{
        if (!(this.activableAvec(objet))){
            throw new ActivationImpossibleAvecObjetException("impossible d'activer la porte avec cet objet");
        }
        if (!(this.serrure == null)){
            if ((objet instanceof PiedDeBiche pbd) && (this.getEtat() == Etat.VERROUILLE)){
                this.serrure = null;
                this.etat = Etat.OUVERT;
            }else{
                if ((this.serrure.activableAvec(objet)) && (this.getEtat() == etat.VERROUILLE)){
                    this.etat = Etat.OUVERT;
                }else{
                    if((this.serrure.activableAvec(objet)) && !(this.getEtat() == etat.VERROUILLE)){
                        this.etat = Etat.VERROUILLE;
                    }
                }
            }
        }else{
            throw new ActivationImpossibleException("impossible d'activer la porte car pas de serrure");
        }
            
    }


    public Etat getEtat(){
        return this.etat;
    }
 
    public Serrure getSerrure(){
        return this.serrure;
    }

}

