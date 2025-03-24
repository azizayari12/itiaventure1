package fr.insarouen.iti.prog.aventure.data;


import java.io.ObjectInputStream;
import fr.insarouen.iti.prog.aventure.Monde;
import java.io.IOException;



public class LecteurSerialisation implements Lecteur{


    private ObjectOutputStream ois;
    

    public LecteurSerialisation(ObjectInputStream ois) throws IOException{
        
        this.ois=ois;
    }

    @Override
    public Monde getMonde(){

        Monde m= (Monde).this.ois.readObject();

    }

}