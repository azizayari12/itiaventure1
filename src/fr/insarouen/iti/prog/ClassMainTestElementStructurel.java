package fr.insarouen.iti.prog;

import fr.insarouen.iti.prog.aventure.elements.structure.ElementStructurel;

import fr.insarouen.iti.prog.aventure.elements.Entite;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.EntiteDejaDansUnAutreMondeException;

/**
 * La classe {@code ClassMainTestElementStructurel} est une classe de test qui permet de vérifier
 * le bon fonctionnement de la classe {@link ElementStructurel}.
 * 
 * Elle crée un monde, puis un élément structurel dans ce monde, et enfin elle affiche cet élément
 * à l'aide de la méthode {@link ElementStructurel#toString()}.
 */
public class ClassMainTestElementStructurel{

    public static void main(String[] args) {
        try{
        // Création d'un monde
        Monde monde1= new Monde("monde1");

        // Création d'un élément structurel dans le monde
        ElementStructurel eltstrct1 = new ElementStructurel("eltstrct1",monde1){};

        // Affichage de l'élément structurel
        System.out.println(eltstrct1);
        }catch (NomDEntiteDejaUtiliseDansLeMondeException e){
            e.printStackTrace();
        }
        catch (EntiteDejaDansUnAutreMondeException e){
            e.printStackTrace();            
        }


    }

}