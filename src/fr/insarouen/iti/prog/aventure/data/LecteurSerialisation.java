package fr.insarouen.iti.prog.aventure.data;


import java.io.ObjectInputStream;
import fr.insarouen.iti.prog.aventure.Monde;
import java.io.IOException;
import java.lang.ClassNotFoundException;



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

}