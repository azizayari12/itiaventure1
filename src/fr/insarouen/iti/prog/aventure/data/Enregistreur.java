package fr.insarouen.iti.prog.aventure.data;

import fr.insarouen.iti.prog.aventure.Monde;

public interface Enregistreur{

    void enregistrer(Monde monde) throws Throwable;
}