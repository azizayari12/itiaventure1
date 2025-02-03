package fr.insarouen.iti.prog;

import fr.insarouen.iti.prog.aventure.elements.objets.Objet;

import fr.insarouen.iti.prog.aventure.elements.Entite;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.EntiteDejaDansUnAutreMondeException;

/**
 * La classe {@code ClassMainTestObjet} est une classe de test permettant de vérifier
 * le bon fonctionnement de la classe {@link Objet}.
 * 
 * Elle crée un monde et un objet dans ce monde, puis teste les fonctionnalités spécifiques à l'objet,
 * comme la méthode {@link Objet#estDeplacable()} pour vérifier si l'objet est déplaçable, 
 * ainsi que la méthode {@link Objet#toString()} pour afficher l'objet.
 */
public class ClassMainTestObjet{

    public static void main(String[] args) {
        try{
        Monde monde1= new Monde("monde1");

        Objet objet1 = new Objet("objet1",monde1){
            public boolean estDeplacable(){
                return false;
            }
        };

        System.out.println(objet1.estDeplacable());
        System.out.println(objet1);
        }catch (NomDEntiteDejaUtiliseDansLeMondeException e){
            e.printStackTrace();
        }
        catch (EntiteDejaDansUnAutreMondeException e){
            e.printStackTrace();            
        }
        
    }

}