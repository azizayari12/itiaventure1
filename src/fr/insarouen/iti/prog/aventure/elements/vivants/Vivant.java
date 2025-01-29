package fr.insarouen.iti.prog.aventure.elements.vivants;


import fr.insarouen.iti.prog.aventure.elements.Entite;
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;



public class Vivant extends Entite{

    private int pointVie;
    private int pointForce;
    private Piece piece;
    private Objet[] objet;

    public Vivant (String nom, Monde monde, int pointVie, int pointForce, Piece piece, Objet... objet){
        super(nom,monde);
        this.pointVie = pointVie;
        this.pointForce = pointForce;
        this.piece = piece;
        this.piece.entrer(this);
        this.objet = objet;
    }


    public void prendre(Objet objet){
        int len = this.objet.length;
        Objet[] new_objet = new Objet[len+1];
        for (int i=0; i<len; i++){
            new_objet[i] = this.objet[i];
        }
        new_objet[len] = this.piece.retirer(objet);
        this.objet = new_objet;
    }

    public void prendre(String nom){
        int len = this.objet.length;
        Objet[] new_objet = new Objet[len+1];
        for (int i=0; i<len; i++){
            new_objet[i] = this.objet[i];       
        }
        new_objet[len] = this.piece.retirer(nom);
        this.objet = new_objet;
        
    }

    public void deposer(Objet objet){

        if (this.objet.length >0 && this.possede(objet)){
            
            boolean trouve = false;
            Objet[] new_objets= new Objet[this.objet.length-1];

            for (int i=0; i<this.objet.length ;i++){

                if (!this.objet[i].equals(objet)){
                    if (!trouve){
                        new_objets[i]=this.objet[i];
                    }else{
                        new_objets[i-1] = this.objet[i];
                    }

                }else{
                    this.piece.deposer(this.objet[i]);
                    trouve=true;
                }
            }
        this.objet = new_objets;
        }

    }

    public void deposer(String nom){
        if (this.objet.length >0 && this.getObjet(nom) != null){
            
            boolean trouve = false;
            Objet[] new_objets= new Objet[this.objet.length-1];

            for (int i=0; i<this.objet.length ;i++){

                if (!this.objet[i].getNom().equals(nom)){
                    if (!trouve){
                        new_objets[i]=this.objet[i];
                    }else{
                        new_objets[i-1] = this.objet[i];
                    }

                }else{
                    this.piece.deposer(this.objet[i]);
                    trouve=true;
                }
            }
        this.objet = new_objets;
        } 
    }

    public Objet getObjet( String nomObjet ){
        
        Objet obj=null;
        boolean res=false; 
        int i=0;
        while (i < this.objet.length && !res){

            if (this.objet[i].getNom().equals(nomObjet)){
                
                res=true;
                obj=this.objet[i];

            }else {
                i++;
            }
        }
        return obj;
    }

    public Objet[] getObjets(){
        
        Objet[] o = this.objet.clone();
        return o;
    }

    public boolean possede(Objet objet){
        int i = 0;
        boolean res = false;
        while (i<this.objet.length && !(res)){
            if (this.objet[i].equals(objet)){
                res = true;
            }else{
                i++;
            }
        }
        return res;
    }
   
    public String toString(){
        String ch1="";
        for (int i=0 ; i<this.objet.length;i++){
            ch1=ch1+" "+this.objet[i].toString();
        }

    return String.format("%s : point de vie : %d, point de force : %d, piece : %s, objets : %s", super.toString(), this.pointVie, this.pointForce, this.piece.getNom().toString(),ch1);
    }
}