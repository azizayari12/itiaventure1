package fr.insarouen.iti.prog.aventure.data;


import java.io.ObjectInputStream;
import fr.insarouen.iti.prog.aventure.Monde;
import java.io.IOException;
import java.lang.ClassNotFoundException;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFin;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFinVivantDansPiece;
import java.util.Collection;



public class LecteurSerialisation implements Lecteur{


    private ObjectInputStream ois;
    

    public LecteurSerialisation(ObjectInputStream ois) throws ClassNotFoundException,IOException{
        
        this.ois=ois;
    }

    @Override
    public Monde getMonde(){
        try{
            Monde m = null;
            m = (Monde)this.ois.readObject();
            return m;
        } catch(IOException e){
            e.printStackTrace();
        } catch (ClassNotFoundException e){
            e.printStackTrace();
        }
        return null;
    }

    @Override 
    public Collection<ConditionDeFin> getConditionsDeFin(){
    
        try {
            Collection<ConditionDeFin> conditionsDeFin = null;
            conditionsDeFin=(Collection<ConditionDeFin>)this.ois.readObject();
            return conditionsDeFin;
        } catch(IOException e){
            e.printStackTrace();
        } catch (ClassNotFoundException e){
            e.printStackTrace();
        }
        return null;
    }

}