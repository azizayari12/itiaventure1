package fr.insarouen.iti.prog;

import fr.insarouen.iti.prog.aventure.elements.Entite;
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.elements.vivants.Vivant;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.EntiteDejaDansUnAutreMondeException;
import fr.insarouen.iti.prog.aventure.elements.structure.ObjetAbsentDeLaPieceException;
import fr.insarouen.iti.prog.aventure.elements.structure.VivantAbsentDeLaPieceException;
import fr.insarouen.iti.prog.aventure.elements.vivants.ObjetNonPossedeParLeVivantException;
import fr.insarouen.iti.prog.aventure.elements.objets.ObjetNonDeplacableException;


public class ClassMainTestVivantEtPiece{

    public static void main(String[] args) {
        try{
        Monde monde1 = new Monde("monde1");

        Objet objet1 = new Objet("objet1", monde1){
            public boolean estDeplacable(){
            return true;
            }
        };

        Objet objet2 = new Objet("objet2", monde1){
            public boolean estDeplacable(){
            return true;
            }
        };

        Piece piece1 = new Piece("piece1",monde1);
        Piece piece2 = new Piece("piece2",monde1);

        Vivant vivant1 = new Vivant("vivant1", monde1, 100, 250, piece1, objet1, objet2);
        Vivant vivant2 = new Vivant("vivant2", monde1, 0, 0, piece1, objet1);
        Vivant vivant3 = new Vivant("vivant3", monde1, 0, 0, piece1, objet1);


        //instanciation des objets
        System.out.println("instanciation des données :");
        System.out.println(monde1);
        System.out.println(objet1);
        System.out.println(piece1);
        System.out.println(vivant1);
        System.out.println(" ");

        //On fait entrer 2 vivants dans une piece2 et on affiche
        System.out.println("Sortie vivant1 et vivant2 de piece1 et entree dans piece2 :");
        piece1.sortir(vivant2);
        piece1.sortir(vivant1);
        piece2.entrer(vivant1);
        piece2.entrer(vivant2);        
        System.out.println(piece1);
        System.out.println(piece2);
        System.out.println(" ");   

        //On fait sortir le vivant2 en faisnat passer une chaine de caractere dans les parametres
        System.out.println("On remet vivant1 et vivant2 dans la piece1 :");
        piece2.sortir("vivant2");
        piece1.entrer(vivant2);
        piece2.sortir("vivant1");
        piece1.entrer(vivant1);  
        System.out.println(piece1);
        System.out.println(" ");



        //On test getVivant (on recupere tous les vivants dans le piece)
        System.out.println("On recupere tous les vivants dans la piece1 :");
        Vivant[] vivants_dans_piece = piece1.getVivants();
        for (int i=0; i<piece1.getVivants().length; i++){
            System.out.println(vivants_dans_piece[i]);
        }
        System.out.println(" "); 

        //On test getObjet pour l'objet2 du vivant1
        System.out.println("On recupere l'objet 2 du vivant1 :");
        System.out.println(vivant1.getObjet("objet2"));
        System.out.println(" ");

        //On test getObjets pour le vivant1
        System.out.println("On recupere tous les objets du vivant1");
        Objet[] objet_du_vivant = vivant1.getObjets();
        for (int i=0; i<vivant1.getObjets().length; i++){
            System.out.println(objet_du_vivant[i]);
        } 
        System.out.println(" ");

        //On test le depot et la reprise d'objets
        System.out.println("On depose l'objet1 du vivant1. Objets restants:");
        vivant1.deposer(objet1);
        
        Objet[] objet_du_vivant1_2 = vivant1.getObjets();
        for (int i=0; i<vivant1.getObjets().length; i++){
            System.out.println(objet_du_vivant1_2[i]);
        }
        
        System.out.println("On depose l'objet2 du vivant1...");
        vivant1.deposer("objet2");

        System.out.println("On regarde si la piece1 contient les objets 1 et 2 :");
        boolean contient_objet1 = piece1.contientObjet(objet1);
        boolean contient_objet2 = piece1.contientObjet("objet2");
        System.out.println(contient_objet1);
        System.out.println(contient_objet2);


        System.out.println("Voici la liste des objets dans la piece1 :");
        Objet[] objet_dans_piece1 = piece1.getObjets();
        for (int i=0; i<piece1.getObjets().length; i++){
            System.out.println(objet_dans_piece1[i]);
        }

        System.out.println("On reprend les objets avec le vivant1 :");
        vivant1.prendre(objet1);
        vivant1.prendre("objet2");
        objet_du_vivant1_2 = vivant1.getObjets();
        for (int i=0; i<vivant1.getObjets().length; i++){
            System.out.println(objet_du_vivant1_2[i]);
        }


        System.out.println("Voici les objets dans la piece1 restant :");
        objet_dans_piece1 = piece1.getObjets();
        for (int i=0; i<piece1.getObjets().length; i++){
            System.out.println(objet_dans_piece1[i]);
        }    
        }catch (NomDEntiteDejaUtiliseDansLeMondeException e){
            e.printStackTrace();
        }
        catch (EntiteDejaDansUnAutreMondeException e){
            e.printStackTrace();            
        }
        catch (ObjetAbsentDeLaPieceException e){
            e.printStackTrace();
        }
        catch (VivantAbsentDeLaPieceException e){
            e.printStackTrace();
        }
        catch (ObjetNonPossedeParLeVivantException e){
            e.printStackTrace();
        }
        catch (ObjetNonDeplacableException e){
            e.printStackTrace();
        }
        



    }

}