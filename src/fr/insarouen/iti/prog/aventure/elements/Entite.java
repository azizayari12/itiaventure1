package fr.insarouen.iti.prog.aventure.elements;

import fr.insarouen.iti.prog.aventure.Monde;

public class Entite{
   
    private String nom;

    private Monde monde;

    public Entite( String nom, Monde monde){
        this.monde = monde;
        this.nom = nom;
        this.monde.ajouterEntite(this);
        

    }

    public String getNom(){
        return this.nom;
    }

    public Monde getMonde(){
        return this.monde;
    }

    public String toString(){
        return String.format("%s",this.nom);
    }

    public boolean equals(Object o){
        if (o==this)
            return true;
        if (o==null || this.getClass() != o.getClass())
            return false;
        Entite e = (Entite) o;
        return (this.nom == e.nom) && (this.monde == e.monde);
    }

    public int hashCode(){
        return 13*this.nom.hashCode() + 17*this.monde.hashCode();
    }

}
