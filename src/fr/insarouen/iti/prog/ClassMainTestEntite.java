package fr.insarouen.iti.prog;

import fr.insarouen.iti.prog.aventure.elements.Entite;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.EntiteDejaDansUnAutreMondeException;

/**
 * La classe {@code ClassMainTestEntite} est une classe de test permettant de vérifier
 * le bon fonctionnement de la classe {@link Entite}.
 * 
 * Elle crée un monde, puis deux entités dans ce monde. Elle teste l'accès aux informations des entités
 * telles que leur nom et leur monde, ainsi que la méthode {@link Entite#equals(Object)} et la méthode 
 * {@link Entite#toString()} pour vérifier leur bon fonctionnement.
 */
public class ClassMainTestEntite {

    public static void main(String[] args) {
        try{
        Monde monde = new Monde("Monde1");

        Entite entite1 = new Entite("entite1",monde){};

        entite1.getMonde();
        entite1.getNom();
        Entite entite2 = new Entite("entite1",monde){};

        System.out.println(entite1.getNom());
        System.out.println(entite1.getMonde());
        System.out.println(entite1.equals(entite2));
        System.out.println(entite1);
        }catch (NomDEntiteDejaUtiliseDansLeMondeException e){
            e.printStackTrace();
        }
        catch (EntiteDejaDansUnAutreMondeException e){
            e.printStackTrace();            
        }


    }

}
