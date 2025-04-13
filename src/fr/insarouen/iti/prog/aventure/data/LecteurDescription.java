package fr.insarouen.iti.prog.aventure.data;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.data.Lecteur;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Serrure;
import fr.insarouen.iti.prog.aventure.elements.structure.Porte;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Cle;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.EntiteDejaDansUnAutreMondeException;
import fr.insarouen.iti.prog.aventure.elements.Entite;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.elements.vivants.JoueurHumain;

import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFin;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFinVivantDansPiece;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFinVivantDansPieceEtPossedeObjets;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFinVivantMort;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFinVivantPossedeObjets;


import fr.insarouen.iti.prog.aventure.EtatDuJeu;
import fr.insarouen.iti.prog.aventure.elements.vivants.Vivant;


import java.io.Reader;
import java.io.IOException;
import java.util.Scanner;

import java.util.List;
import java.util.ArrayList;
import java.util.Collection;



public class LecteurDescription implements Lecteur{

    private Monde monde = null;
    private Collection<ConditionDeFin> conditionsDeFin = new ArrayList<>();

    public LecteurDescription(Reader reader)throws IOException,NomDEntiteDejaUtiliseDansLeMondeException{

        Scanner sc = new Scanner(reader);

        while (sc.hasNextLine()) {
                String ligne = sc.nextLine();
                Scanner scLigne = new Scanner(ligne);
                String type = scLigne.next();

                switch (type){
                    case "Monde":
                        this.creerMonde(scLigne.next());
                        break;
                    case "Piece":
                        this.creerPiece(scLigne.next());
                        break;
                    case "PorteSerrure":
                        this.creerPorteSerrure(scLigne.next(),scLigne.next(),scLigne.next());
                        break;
                    case "Porte":
                        this.creerPorte(scLigne.next(),scLigne.next(),scLigne.next());
                        break;
                    case "Cle":
                        this.creerUneCle(scLigne.next(),scLigne.next());
                        break;
                    case "JoueurHumain":
                        this.creerJoueurHumain(scLigne.next(),scLigne.nextInt(),scLigne.nextInt(),scLigne.next());
                        break;
                    case "ConditionDeFinVivantDansPiece":
                        this.ajouterConditionVivantDansPiece(scLigne.next(), scLigne.next(), scLigne.next());
                        break;
                    case "ConditionDeFinVivantDansPieceEtPossedeObjets":
                        this.ajouterConditionVivantDansPieceEtPossedeObjets(scLigne);
                        break;
                    case "ConditionDeFinVivantMort":
                        this.ajouterConditionVivantMort(scLigne.next(), scLigne.next());
                        break;
                    case "ConditionDeFinVivantPossedeObjets":
                        this.ajouterConditionVivantPossedeObjets(scLigne);
                        break;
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

    private EtatDuJeu getEtat(String etatStr){
        switch(etatStr){
            case "ECHEC":
                return EtatDuJeu.ECHEC;
            case "SUCCES":
                return EtatDuJeu.SUCCES;
            case "ENCOURS":
                return EtatDuJeu.ENCOURS;
            default:
                return null;
        }
    }


    private void ajouterConditionVivantDansPiece(String etat, String nomVivant, String nomPiece){
        Vivant leVivant = (Vivant)(this.getMonde().getEntite(nomVivant));
        Piece laPiece = (Piece)(this.getMonde().getEntite(nomPiece));
        EtatDuJeu lEtat = this.getEtat(etat);
        ConditionDeFinVivantDansPiece laCondition = new ConditionDeFinVivantDansPiece(lEtat, leVivant, laPiece);
        this.getConditionsDeFin().add(laCondition);
    }

    private void ajouterConditionVivantDansPieceEtPossedeObjets(Scanner ligneScanner){
        EtatDuJeu etat = this.getEtat(ligneScanner.next());
        Vivant vivant = (Vivant)this.monde.getEntite(ligneScanner.next());          
        Piece piece = (Piece)this.monde.getEntite(ligneScanner.next());
        List<Objet> lObj = new ArrayList<>();
        do{
            lObj.add((Objet)this.monde.getEntite(ligneScanner.next()));
        } while(ligneScanner.hasNext());
        Objet[] tabObj = lObj.toArray(new Objet[lObj.size()]);
        this.conditionsDeFin.add(new ConditionDeFinVivantDansPieceEtPossedeObjets(etat, vivant, piece, tabObj));
    }

    private void ajouterConditionVivantMort(String etatStr, String vivantStr){
        EtatDuJeu etat = this.getEtat(etatStr);
        Vivant vivant = (Vivant)this.monde.getEntite(vivantStr);
        this.conditionsDeFin.add(new ConditionDeFinVivantMort(etat, vivant));
    }

    private void ajouterConditionVivantPossedeObjets(Scanner ligneScanner){
        EtatDuJeu etat = this.getEtat(ligneScanner.next());
        Vivant vivant = (Vivant)this.monde.getEntite(ligneScanner.next());          
        List<Objet> lObj = new ArrayList<>();
        do{
            lObj.add((Objet)this.monde.getEntite(ligneScanner.next()));
        } while(ligneScanner.hasNext());
        Objet[] tabObj = lObj.toArray(new Objet[lObj.size()]);
        this.conditionsDeFin.add(new ConditionDeFinVivantPossedeObjets(etat, vivant, tabObj));
    }
}