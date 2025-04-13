package fr.insarouen.iti.prog.aventure.data;

import java.io.ObjectOutputStream;
import fr.insarouen.iti.prog.aventure.Monde;
import java.io.IOException;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFin;
import java.util.Collection;


public class EnregistreurSerialisation implements Enregistreur{


    private ObjectOutputStream oos;

    public EnregistreurSerialisation(ObjectOutputStream oos) throws IOException{
        
        this.oos=oos;
    }

    @Override
    public void enregistrer(Monde monde,  Collection<ConditionDeFin> conditionsDeFin) throws IOException{

        this.oos.writeObject(monde);
        this.oos.writeObject(conditionsDeFin);
        this.oos.close();
    }

}
