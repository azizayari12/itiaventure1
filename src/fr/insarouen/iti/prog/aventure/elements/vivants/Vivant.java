package fr.insarouen.iti.prog.aventure.elements.vivants;


import fr.insarouen.iti.prog.aventure.elements.Entite;
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.EntiteDejaDansUnAutreMondeException;
import fr.insarouen.iti.prog.aventure.elements.structure.ObjetAbsentDeLaPieceException;
import fr.insarouen.iti.prog.aventure.elements.objets.ObjetNonDeplacableException;
import fr.insarouen.iti.prog.aventure.elements.structure.VivantAbsentDeLaPieceException;

/**
 * La classe Vivant représente un être vivant dans le monde du jeu.
 * Un vivant possède des points de vie, des points de force, une position dans une pièce et peut porter des objets.
 */

public class Vivant extends Entite{

    private int pointVie;
    private int pointForce;
    private Piece piece;
    private Objet[] objet;

    /**
     * Constructeur de la classe Vivant. 
     * Ajoute le vivant dans la pièce où il se trouve.
     *
     * @param nom       Le nom du vivant.
     * @param monde     Le monde dans lequel le vivant existe.
     * @param pointVie  Les points de vie du vivant.
     * @param pointForce Les points de force du vivant.
     * @param piece     La pièce où se trouve le vivant.
     * @param objet     Les objets que le vivant possède.
     */

    public Vivant (String nom, Monde monde, int pointVie, int pointForce, Piece piece, Objet... objet) throws NomDEntiteDejaUtiliseDansLeMondeException, EntiteDejaDansUnAutreMondeException, VivantAbsentDeLaPieceException{
        super(nom,monde);
        this.pointVie = pointVie;
        this.pointForce = pointForce;
        this.piece = null;
        piece.entrer(this);
        this.objet = objet;
    }

    /**
     * Permet au vivant de prendre un objet présent dans la pièce.
     * Cet objet n'apparait plus dans la pièce.
     *
     * @param objet L'objet à prendre.
     */

    public void prendre(Objet objet) throws ObjetAbsentDeLaPieceException, ObjetNonDeplacableException{
        if (!objet.estDeplacable()){
            throw new ObjetNonDeplacableException(objet.getNom()+"ne peut pas etre déplacé.");
        }

        int len = this.objet.length;
        Objet[] new_objet = new Objet[len+1];
        for (int i=0; i<len; i++){
            new_objet[i] = this.objet[i];
        }
        new_objet[len] = this.piece.retirer(objet);
        this.objet = new_objet;
    }

    /**
     * Permet au vivant de prendre un objet présent dans la pièce par son nom.
     * Cet objet n'apparait plus dans la pièce.
     *
     * @param nom Le nom de l'objet à prendre.
     */

    public void prendre(String nom) throws ObjetAbsentDeLaPieceException, ObjetNonDeplacableException, ObjetNonPossedeParLeVivantException{
        int len = this.objet.length;
        Objet[] new_objet = new Objet[len+1];
        for (int i=0; i<len; i++){
            new_objet[i] = this.objet[i];       
        }
        new_objet[len] = this.piece.retirer(nom);
        this.objet = new_objet;
        
        Objet objet = this.getObjet(nom);
        if (!objet.estDeplacable()){
            throw new ObjetNonDeplacableException(objet.getNom()+"ne peut pas etre déplacé.");
        }
    }

    /**
     * Permet au vivant de déposer un objet dans la pièce actuelle.
     * L'objet n'apparait plus sur le vivant mais apparait dans la pièce.
     *
     * @param objet L'objet à déposer.
     */    

    public void deposer(Objet objet) throws ObjetNonPossedeParLeVivantException{
        
        if (!this.possede(objet)){
            throw new ObjetNonPossedeParLeVivantException("le vivant ne possede pas l'objet en question.");
        }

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

    /**
     * Permet au vivant de déposer un objet dans la pièce actuelle par son nom.
     * L'objet n'apparait plus sur le vivant mais apparait dans la pièce.
     *
     * @param nom Le nom de l'objet à déposer.
     */    

    public void deposer(String nom) throws ObjetNonPossedeParLeVivantException{
        if (this.getObjet(nom)==null){
            throw new ObjetNonPossedeParLeVivantException("le vivant ne possede pas l'objet en question.");
        }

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

    /**
     * Retourne un objet possédé par le vivant à partir de son nom.
     *
     * @param nomObjet Le nom de l'objet recherché.
     * @return L'objet correspondant ou null s'il n'est pas trouvé.
     */

    public Objet getObjet( String nomObjet ) throws ObjetNonPossedeParLeVivantException{
        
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
        if (obj == null){
            throw new ObjetNonPossedeParLeVivantException("le vivant n''a pas cet objet");
        }else{
            return obj;
        }
    }

    /**
     * Retourne la liste des objets possédés par le vivant.
     *
     * @return Un tableau des objets possédés.
     */

    public Objet[] getObjets(){
        
        Objet[] o = this.objet.clone();
        return o;
    }

    /**
     * Vérifie si le vivant possède un objet donné.
     *
     * @param objet L'objet à vérifier.
     * @return true si l'objet est possédé, sinon false.
     */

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

    public void setPiece(Piece piece){
        if (piece != null){
            piece.entrer(this);
        } else{
            Piece pieceCourante = this.piece;
            if (pieceCourante != null && pieceCourante.contientVivant(this)){
                try{
                    piece.sortir(this);
                } catch (VivantAbsentDeLaPieceException e){
                    throw new Error("ne devrait pas arriver", e);
                }
            }
        }
        this.piece = piece;
    } 

    public Piece getPiece(){
        return this.piece;
    }   

    /**
     * Retourne une représentation textuelle du vivant.
     *
     * @return Une chaîne décrivant le vivant.
     */
   
    public String toString(){
        String ch1="";
        for (int i=0 ; i<this.objet.length;i++){
            ch1=ch1+" "+this.objet[i].toString();
        }

    return String.format("%s : point de vie : %d, point de force : %d, piece : %s, objets : %s", super.toString(), this.pointVie, this.pointForce, this.piece.getNom().toString(),ch1);
    }
}