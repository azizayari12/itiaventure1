package fr.insarouen.iti.prog;

import fr.insarouen.iti.prog.aventure.elements.objets.PiedDeBiche;

import fr.insarouen.iti.prog.aventure.elements.objets.Objet;

import fr.insarouen.iti.prog.aventure.elements.Entite;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.EntiteDejaDansUnAutreMondeException;

/**
 * La classe {@code ClassMainTestPiedDeBiche} est une classe de test permettant de vérifier
 * le bon fonctionnement de la classe {@link PiedDeBiche}.
 * 
 * Elle crée un monde et un pied-de-biche dans ce monde, puis teste les fonctionnalités spécifiques à cet objet,
 * comme la méthode {@link PiedDeBiche#estDeplacable()} pour vérifier si le pied-de-biche est déplaçable, 
 * ainsi que la méthode {@link PiedDeBiche#toString()} pour afficher l'objet pied-de-biche.
 */
public class ClassMainTestPiedDeBiche{

    public static void main(String[] args) {
        try{
        Monde monde1= new Monde("monde1");

        PiedDeBiche pdb1 = new PiedDeBiche("pdb1",monde1);

        System.out.println(pdb1.estDeplacable());
        System.out.println(pdb1);            
        }catch (NomDEntiteDejaUtiliseDansLeMondeException e){
            e.printStackTrace();
        }
        catch (EntiteDejaDansUnAutreMondeException e){
            e.printStackTrace();            
        }


    }

}