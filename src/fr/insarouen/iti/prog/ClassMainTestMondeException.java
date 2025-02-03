package fr.insarouen.iti.prog;

import fr.insarouen.iti.prog.aventure.elements.Entite;

import fr.insarouen.iti.prog.aventure.Monde;

import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.EntiteDejaDansUnAutreMondeException;


/**
 * La classe {@code ClassMainTestMonde} est une classe de test permettant de vérifier
 * le bon fonctionnement de la classe {@link Monde}.
 * 
 * Elle crée un monde, puis plusieurs entités dans ce monde. Elle teste l'accès aux informations du monde,
 * comme son nom et ses entités, ainsi que la méthode {@link Monde#getEntite(String)} pour récupérer une
 * entité par son nom, et la méthode {@link Monde#toString()} pour afficher le contenu du monde.
 */
public class ClassMainTestMondeException{

    public static void main(String[] args)throws NomDEntiteDejaUtiliseDansLeMondeException, EntiteDejaDansUnAutreMondeException{
        
        Monde monde1 = new Monde("Monde1");

        Entite entite1 = new Entite("entite1",monde1){};
        Monde monde2 = new Monde("Monde2");
        
        try{

        Entite entite2 = new Entite("entite2",monde1){};
        }catch (NomDEntiteDejaUtiliseDansLeMondeException e){
            e.printStackTrace();
        }

        try{
            

            monde2.ajouterEntite(entite1);


        }catch (EntiteDejaDansUnAutreMondeException e){
            e.printStackTrace();            
        }
 

    }
    }

