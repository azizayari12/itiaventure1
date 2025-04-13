package fr.insarouen.iti.prog.aventure.data;


import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.data.Lecteur;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Serrure;
import fr.insarouen.iti.prog.aventure.elements.structure.Porte;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Cle;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.EntiteDejaDansUnAutreMondeException;
import fr.insarouen.iti.prog.aventure.elements.Entite;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.elements.vivants.JoueurHumain;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFin;

import java.io.Reader;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.InputStream;

import java.util.List;
import java.util.ArrayList;
import java.util.Collection;




public class LecteurSerialisation implements Lecteur{


    private ObjectInputStream ois;
    private Monde monde;
    private List<ConditionDeFin> conditions;

    

    public LecteurSerialisation(ObjectInputStream ois) throws ClassNotFoundException,IOException{    
        this.ois = ois;

        Object mondeObj = this.ois.readObject();
        if (!(mondeObj instanceof Monde)) {
            throw new ClassNotFoundException("L'objet lu n'est pas de type Monde");
        }
        this.monde = (Monde) mondeObj;
    
        Object conditionsObj = this.ois.readObject();
        if (!(conditionsObj instanceof List)) {
            throw new ClassNotFoundException("L'objet lu n'est pas une List");
        }
        this.conditions = (List<ConditionDeFin>) conditionsObj;
        ois.close();
    }

    @Override
    public Monde getMonde(){
        return this.monde;
    }

    @Override 
    public Collection<ConditionDeFin> getConditionsDeFin(){
        return this.conditions;
    }
}