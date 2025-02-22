package fr.insarouen.iti.prog.aventure.elements.structure;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.elements.vivants.Vivant;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.EntiteDejaDansUnAutreMondeException;

public class Piece extends ElementStructurel {

    private Objet[] objets;
    private Vivant[] vivants;

    public Piece (String nom, Monde monde) throws NomDEntiteDejaUtiliseDansLeMondeException, EntiteDejaDansUnAutreMondeException{

        super(nom,monde);
        this.objets=new Objet[0];
        this.vivants=new Vivant[0];
    }

    /**
     * Vérifie si un objet est présent dans la pièce.
     *
     * @param objet L'objet à rechercher.
     * @return true si l'objet est présent, sinon false.
     */

    public boolean contientObjet(Objet objet){

        int i = 0;
        boolean res = false;
        while (i<this.objets.length && !(res)){
            if (this.objets[i].equals(objet)){
                res = true;
            }else{
                i++;
            }
        }
        return res;
    }

    /**
     * Vérifie si un objet portant un nom spécifique est présent dans la pièce.
     *
     * @param nomObjet Le nom de l'objet recherché.
     * @return true si un objet avec ce nom est présent, sinon false.
     */

    public boolean contientObjet(String nomObjet){

        int i = 0;
        boolean res = false;
        while (i<this.objets.length && !(res)){
            if (this.objets[i].getNom().equals(nomObjet)){
                res = true;
            }else{
                i++;
            }
        }
        return res;
    }

    /**
     * Dépose un objet dans la pièce.
     *
     * @param objet L'objet à déposer.
     */    

    public void deposer(Objet objet){

        int len = this.objets.length;
        Objet[] new_objets = new Objet[len+1];
        for (int i=0; i<len; i++){
            new_objets[i] = this.objets[i];
        }
        new_objets[len] = objet;
        this.objets = new_objets;
        
    }

    /**
     * Retire un objet de la pièce.
     *
     * @param objet L'objet à retirer.
     * @return L'objet retiré ou null s'il n'est pas trouvé.
     */

    public Objet retirer(Objet objet) throws ObjetAbsentDeLaPieceException{

        Objet objet_ret = null;
        if (!this.contientObjet(objet)){
            throw new ObjetAbsentDeLaPieceException("L'objet n'est pas présent dans la pièce.");
        }
        if (this.objets.length >0 && this.contientObjet(objet)){
            
            boolean trouve = false;
            Objet[] new_objets= new Objet[this.objets.length-1];

            for (int i=0; i<this.objets.length ;i++){

                if (!this.objets[i].equals(objet)){
                    if (!trouve){
                        new_objets[i]=this.objets[i];
                    }else{
                        new_objets[i-1] = this.objets[i];
                    }

                }else{
                    objet_ret = this.objets[i];
                    trouve=true;
                }
            }
        this.objets = new_objets;
        }
        return objet_ret;  

    }

    /**
     * Retire un objet de la pièce par son nom.
     *
     * @param nom Le nom de l'objet à retirer.
     * @return L'objet retiré ou null s'il n'est pas trouvé.
     */

    public Objet retirer(String nom) throws ObjetAbsentDeLaPieceException{

        Objet objet_ret = null;
        if (!this.contientObjet(nom)){
            throw new ObjetAbsentDeLaPieceException("L'objet n'est pas présent dans la pièce.");
        }
        if (this.objets.length >0 && this.contientObjet(nom)){
            
            boolean trouve = false;
            Objet[] new_objets= new Objet[this.objets.length-1];

            for (int i=0; i<this.objets.length ;i++){

                if (!this.objets[i].getNom().equals(nom)){
                    if (!trouve){
                        new_objets[i]=this.objets[i];
                    }else{
                        new_objets[i-1] = this.objets[i];
                    }

                }else{
                    objet_ret = this.objets[i];
                    trouve=true;
                }
            }
        this.objets = new_objets;
        }
        return objet_ret;  

    }

    /**
     * Retourne tous les objets présents dans la pièce.
     *
     * @return Un tableau des objets de la pièce.
     */

    public Objet[] getObjets(){
        Objet[] o = this.objets.clone();
        return o;
    }

    /**
     * Vérifie si un vivant est présent dans la pièce.
     *
     * @param vivant Le vivant à rechercher.
     * @return true si le vivant est présent, sinon false.
     */

    public boolean contientVivant (Vivant vivant){
        
        int i = 0;
        boolean res = false;
        while (i<this.vivants.length && !(res)){
            if (this.vivants[i].equals(vivant)){
                res = true;
            }else{
                i++;
            }
        }
        return res;
    
    }

    /**
     * Vérifie si un vivant portant un nom spécifique est présent dans la pièce.
     *
     * @param nomVivant Le nom du vivant recherché.
     * @return true si un vivant avec ce nom est présent, sinon false.
     */

    public boolean contientVivant (String nomVivant){
        
        int i = 0;
        boolean res = false;
        while (i<this.vivants.length && !(res)){
            if (this.vivants[i].getNom().equals(nomVivant)){
                res = true;
            }else{
                i++;
            }
        }
        return res;
    
    }

    /**
     * Ajoute un vivant à la pièce.
     *
     * @param vivant Le vivant à ajouter.
     */

    public void entrer(Vivant vivant) throws VivantAbsentDeLaPieceException{
        if (vivant.getPiece() != null){
            vivant = vivant.getPiece().sortir(vivant);
        }
        int len = this.vivants.length;
        Vivant[] new_vivants = new Vivant[len+1];
        for (int i=0; i<len; i++){
            new_vivants[i] = this.vivants[i];
        }
        new_vivants[len] = vivant;
        this.vivants = new_vivants;
        vivant.setPiece(this);

    }


    /**
     * Retire un vivant de la pièce.
     *
     * @param vivant Le vivant à retirer.
     * @return Le vivant retiré ou null s'il n'est pas trouvé.
     */

    public Vivant sortir(Vivant vivant) throws VivantAbsentDeLaPieceException{

        Vivant vivant_ret = null;
        if (!this.contientVivant(vivant)){
            throw new VivantAbsentDeLaPieceException("le vivant n'est pas dans la pièce.");
        }
        if (this.vivants.length >0 && this.contientVivant(vivant)){
            
            boolean trouve = false;
            Vivant[] new_vivants= new Vivant[this.vivants.length-1];

            for (int i=0; i<this.vivants.length ;i++){

                if (!this.vivants[i].equals(vivant)){
                    if (!trouve){
                        new_vivants[i]=this.vivants[i];
                    }else{
                        new_vivants[i-1] = this.vivants[i];
                    }

                }else{
                    vivant_ret = this.vivants[i];
                    trouve=true;
                }
            }
        this.vivants = new_vivants;
        }
        vivant.setPiece(null);
        return vivant_ret;  

    }

    /**
     * Retire un vivant de la pièce par son nom.
     *
     * @param nomVivant Le nom du vivant à retirer.
     * @return Le vivant retiré ou null s'il n'est pas trouvé.
     */    

    public Vivant sortir(String nomVivant) throws VivantAbsentDeLaPieceException {


        Vivant vivant_ret = null;
        if (!this.contientVivant(nomVivant)){
            throw new VivantAbsentDeLaPieceException("le vivant n'est pas dans la pièce.");
        }

        if (this.vivants.length >0 && this.contientVivant(nomVivant)){
            
            boolean trouve = false;
            Vivant[] new_vivants= new Vivant[this.vivants.length-1];

            for (int i=0; i<this.vivants.length ;i++){

                if (!this.vivants[i].getNom().equals(nomVivant)){
                    if (!trouve){
                        new_vivants[i]=this.vivants[i];
                    }else{
                        new_vivants[i-1] = this.vivants[i];
                    }

                }else{
                    vivant_ret = this.vivants[i];
                    trouve=true;
                }
            }
        this.vivants = new_vivants;
        }
        vivant_ret.setPiece(null);
        return vivant_ret;  
    }

    /**
     * Retourne tous les vivants présents dans la pièce.
     *
     * @return Un tableau des vivants présents.
     */

    public Vivant[] getVivants(){
        Vivant[] v = this.vivants.clone();
        return v;
    }


    /**
     * Retourne une représentation textuelle de la pièce.
     *
     * @return Une chaîne décrivant la pièce.
     */

    public String toString(){

        String ch1="";
        for (int i=0 ; i<this.objets.length;i++){
            ch1=ch1+" "+this.objets[i].toString();
        }
        String ch2="";
        for (int i=0 ; i<this.vivants.length;i++){
            ch2=ch2+" "+this.vivants[i].toString() ;
        }

        return String.format("%s : %s | %s",super.toString(),ch1,ch2);

    }



}