package fr.insarouen.iti.prog.aventure;

import fr.insarouen.iti.prog.aventure.elements.Entite;

public class Monde{
    
    private String nom;
    private Entite[] entites;

    public Monde(String nom){
        this.nom = nom;
        this.entites = new Entite[0];
    }

    public String getNom(){
        return this.nom;
    }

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
        return this.entites[i];
    }


    public void ajouterEntite( Entite entite){
        int len = this.entites.length;
        Entite[] new_entites = new Entite[len+1];
        for (int i=0; i<len; i++){
            new_entites[i] = this.entites[i];
        }
        new_entites[len] = entite;
        this.entites = new_entites;
    }


    public String toString(){
        String ch = ""; 
        for (int i=0; i<this.entites.length; i++){
            ch = ch  + this.entites[i].toString() + " ";
        }

        return String.format("%s:%s",this.getNom(),ch);
    }


}