package fr.insarouen.iti.prog.aventure;

import fr.insarouen.iti.prog.aventure.elements.Entite;

/**
 * La classe {@code Monde} représente un monde dans lequel des entités peuvent exister.
 * Elle permet de gérer une collection d'entités et d'effectuer des opérations comme
 * ajouter une entité ou récupérer une entité par son nom.
 */
public class Monde{
    
    //attributs
    /**
     * Le nom du monde.
     */
    private String nom;

    /**
     * Le tableau d'entités présentes dans le monde.
     */   
    private Entite[] entites;

    //constructeurs
    /**
     * Crée un monde avec un nom spécifié et un tableau d'entités vide (sans entité).
     * 
     * @param nom Le nom du monde.
     */   
    public Monde(String nom){
        this.nom = nom;
        this.entites = new Entite[0];
    }

    //méthodes
    /**
     * Retourne le nom du monde.
     * 
     * @return Le nom du monde.
     */
    public String getNom(){
        return this.nom;
    }

    /**
     * Récupère une entité par son nom dans le monde.
     * 
     * @param nom Le nom de l'entité à rechercher.
     * @return L'entité correspondant au nom donné, ou {@code null} si elle n'existe pas.
     */
    public Entite getEntite(String nom){
        int i = 0;
        boolean res = false;
        while (i<this.entites.length && !(res)){
            if (this.entites[i].getNom() == nom){
                res = true;
            }else{
                i++;
            }
        }
        if (i <this.entites.length){
            return this.entites[i];
        }else{
            return null;
        }
        
    }

    /**
     * Ajoute une nouvelle entité au monde.
     * 
     * @param entite L'entité à ajouter au monde (on cosidère que l'utilisateur n'ajoute pas deux fois la même entité).
     */
    public void ajouterEntite( Entite entite) throws NomDEntiteDejaUtiliseDansLeMondeException, EntiteDejaDansUnAutreMondeException{
        if (this.getEntite(entite.getNom()) != null){
            throw new NomDEntiteDejaUtiliseDansLeMondeException("L'entite existe deja dans le monde.");
        }
        if (entite.getMonde().getNom() != this.getNom()){
            throw new EntiteDejaDansUnAutreMondeException("L'entite existe deja dans un autre monde.");
        }
        int len = this.entites.length;
        Entite[] new_entites = new Entite[len+1];
        for (int i=0; i<len; i++){
            new_entites[i] = this.entites[i];
        }
        new_entites[len] = entite;
        this.entites = new_entites;
    }

    /**
     * Retourne une représentation sous forme de chaîne de caractères du monde et de ses entités.
     * Chaque entité est représentée par son nom, et elles sont séparées par des espaces.
     * 
     * @return Une chaîne de caractères représentant le monde et ses entités.
     */
    public String toString(){
        String ch = ""; 
        for (int i=0; i<this.entites.length; i++){
            ch = ch  + this.entites[i].toString() + " ";
        }

        return String.format("%s:%s",this.getNom(),ch);
    }

}