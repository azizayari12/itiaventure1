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


public class ClassMainTestVivantEtPieceException{

    public static void main(String[] args) {
        try{
        Monde monde1 = new Monde("monde1");

        Objet objet1 = new Objet("objet1", monde1){
            public boolean estDeplacable(){
            return false;
            }
        };

        Objet objet2 = new Objet("objet2", monde1){
            public boolean estDeplacable(){
            return false;
            }
        };

        Piece piece1 = new Piece("piece1",monde1);
        Piece piece2 = new Piece("piece2",monde1);

        Vivant vivant1 = new Vivant("vivant1", monde1, 0, 0, piece1);
        Vivant vivant2 = new Vivant("vivant2", monde1, 0, 0, piece1,objet1, objet2);



        Vivant v = piece1.sortir(vivant2);
        
        vivant1.prendre("objet1");
        vivant1.deposer(objet1);
        vivant1.deposer(objet2);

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