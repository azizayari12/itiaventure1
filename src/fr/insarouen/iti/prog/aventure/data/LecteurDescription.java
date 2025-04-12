package fr.insarouen.iti.prog.aventure.data;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.vivants.Vivant;
import fr.insarouen.iti.prog.aventure.elements.vivants.JoueurHumain;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.elements.structure.Porte;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Serrure;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Cle;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.EtatDuJeu;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFin;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFinVivantDansPiece;
import java.util.Collection;

import java.util.Scanner;
import java.io.Reader;
import java.io.IOException;
import java.util.ArrayList;


public class LecteurDescription implements Lecteur{

    private Monde monde = null;
    private Collection<ConditionDeFin> conditionsDeFin = new ArrayList<>();

    public LecteurDescription(Reader reader)throws IOException,NomDEntiteDejaUtiliseDansLeMondeException{
        String nomMonde=null;
        String nomPiece=null;
        String nomPorte = null;
        String nomPieceA = null;
        String nomPieceB = null;
        String nomHumain = null;
        String nomVivant = null;
        String etat = null;
        int lesPointsDeVie = 0;
        int lesPointsDeForce = 0;


        Scanner sc = new Scanner(reader);

        while (sc.hasNextLine()) {
                String ligne = sc.nextLine();
                Scanner scLigne = new Scanner(ligne);
                String type = scLigne.next();

                switch (type){
                    case "Monde":
                        nomMonde = scLigne.next();
                        this.creerMonde(nomMonde);
                        break;
                    case "Piece":
                        nomPiece = scLigne.next();
                        this.creerPiece(nomPiece);
                        break;
                    case "PorteSerrure":
                        nomPorte = scLigne.next();
                        nomPieceA = scLigne.next();
                        nomPieceB = scLigne.next();
                        this.creerPorteSerrure(nomPorte,nomPieceA,nomPieceB);
                        break;
                    case "Porte":
                        nomPorte = scLigne.next();
                        nomPieceA = scLigne.next();
                        nomPieceB = scLigne.next();
                        this.creerPorte(nomPorte,nomPieceA,nomPieceB);
                        break;
                    case "Cle":
                        nomPorte = scLigne.next();
                        nomPiece = scLigne.next();
                        this.creerUneCle(nomPorte,nomPiece);
                        break;
                    case "JoueurHumain":
                        nomHumain = scLigne.next();
                        lesPointsDeVie = scLigne.nextInt();
                        lesPointsDeForce = scLigne.nextInt();
                        nomPiece = scLigne.next();
                        this.creerJoueurHumain(nomHumain,lesPointsDeVie,lesPointsDeForce,nomPiece);
                        break;
                    case "ConditionDeFinVivantDansPiece":
                        etat = scLigne.next();
                        nomVivant = scLigne.next();
                        nomPiece = scLigne.next();
                        this.ajouterConditionFin(etat, nomVivant, nomPiece);
                    default:
                        break;
                }
        
        }
        sc.close();
    }


    @Override
    public Monde getMonde(){
        return this.monde;
    }

    private void creerMonde(String nom){
        this.monde = new Monde(nom);
    }

    private void creerPiece(String nom){
        try{
            Piece piece = new Piece(nom,this.getMonde());
        }catch (NomDEntiteDejaUtiliseDansLeMondeException e){
            e.printStackTrace();
        }
    }

    private void creerPorteSerrure(String nom, String pieceA, String pieceB){
        
        try{
            Serrure laSerrure = new Serrure(this.getMonde());
            Piece laPieceA = (Piece)(this.getMonde().getEntite(pieceA));
            Piece laPieceB = (Piece)(this.getMonde().getEntite(pieceB));
            Porte porteSerrure = new Porte(nom,this.getMonde(),laSerrure,laPieceA,laPieceB);
        }catch (NomDEntiteDejaUtiliseDansLeMondeException e){
            e.printStackTrace();
        }
    }

    private void creerPorte(String nom, String pieceA, String pieceB){
        
        try{
            Piece laPieceA = (Piece)(this.getMonde().getEntite(pieceA));
            Piece laPieceB = (Piece)(this.getMonde().getEntite(pieceB));
            Porte porte = new Porte(nom,this.getMonde(),laPieceA,laPieceB);
        }catch (NomDEntiteDejaUtiliseDansLeMondeException e){
            e.printStackTrace();
        }
    }

    private void creerUneCle(String nomPorte, String nomPiece){
        try{
            Porte laPorte = (Porte)(this.getMonde().getEntite(nomPorte));
            Serrure laSerrure = laPorte.getSerrure();
            Cle laCle = laSerrure.creerCle();
            Piece laPiece = (Piece)(this.getMonde().getEntite(nomPiece));
            laPiece.deposer(laCle);
        }catch (NomDEntiteDejaUtiliseDansLeMondeException e){
            e.printStackTrace();
        }
    }
    
    private void creerJoueurHumain(String nomHumain, int lesPointsDeVie, int lesPointsDeForce,String nomPiece){
        try{
            Piece laPiece = (Piece)(this.getMonde().getEntite(nomPiece));
            JoueurHumain joueur = new JoueurHumain(nomHumain,this.getMonde(),lesPointsDeVie,lesPointsDeForce,laPiece);
        }catch (NomDEntiteDejaUtiliseDansLeMondeException e){
            e.printStackTrace();
        }
    }

    @Override
    public Collection<ConditionDeFin> getConditionsDeFin(){

        return this.conditionsDeFin;

    }

    private void ajouterConditionFin(String etat, String nomVivant, String nomPiece){
        Vivant leVivant = (Vivant)(this.getMonde().getEntite(nomVivant));
        Piece laPiece = (Piece)(this.getMonde().getEntite(nomPiece));
        EtatDuJeu lEtat = null;

        switch (etat){
            case "SUCCES": 
                lEtat = EtatDuJeu.SUCCES;
                break;
            case "ECHEC":
                lEtat = EtatDuJeu.ECHEC;
                break;
            case "ENCOURS":
                lEtat = EtatDuJeu.ENCOURS;
                break;
            default:
                break;
        }
        ConditionDeFinVivantDansPiece laCondition = new ConditionDeFinVivantDansPiece(lEtat, leVivant, laPiece);
        this.getConditionsDeFin().add(laCondition);
    }

}