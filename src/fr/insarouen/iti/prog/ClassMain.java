package fr.insarouen.iti.prog;

import java.util.Scanner;
import java.io.FileReader;
import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectInputStream;
import java.io.IOException;
import fr.insarouen.iti.prog.aventure.data.LecteurDescription;
import fr.insarouen.iti.prog.aventure.data.EnregistreurSerialisation;
import fr.insarouen.iti.prog.aventure.data.LecteurSerialisation;
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;

public class ClassMain {

    public static void main(String[] args) {
        int selection = 0;
        Scanner scannerChoixMenu = null;
        Scanner scannerSauvegardePath = null;
        Scanner scannerFicPath = null;
        Scanner scannerChargementPath = null;
        Monde monde = null;

        while (selection != 5){
            selection = 0;
            while ((selection < 1) || (selection > 5)){
                System.out.println("--- Menu ---");
                System.out.println("1/ jouer");
                System.out.println("2/ charger un fichier de description");
                System.out.println("3/ sauver la partie actuelle");
                System.out.println("4/ charger une partie");
                System.out.println("5/ quitter");

                scannerChoixMenu = new Scanner(System.in);
                selection = scannerChoixMenu.nextInt();
            }
        
        
        
            switch (selection){
                case 1:
                    System.out.println("Work in process ...");
                    break;

                case 2:
                    System.out.println("Indiquez le fichier de description à charger :");
                    scannerFicPath = new Scanner(System.in);
                    String path = scannerFicPath.nextLine();
                    try (FileReader reader = new FileReader(path)) {
                        LecteurDescription lecteur = new LecteurDescription(reader);
                        monde = lecteur.getMonde();
                        System.out.println("Monde chargé avec succès : " + monde.getNom());
                        System.out.println(monde);
                    } catch (IOException | NomDEntiteDejaUtiliseDansLeMondeException e) {
                        e.printStackTrace();
                    }
                    break;

                case 3:
                    if (monde != null) {
                        System.out.println("Indiquez le fichier où sauvegarder la partie :");
                        scannerSauvegardePath = new Scanner(System.in);
                        String sauvegardePath = scannerSauvegardePath.nextLine();
                        try {
                            FileOutputStream fos = new FileOutputStream(sauvegardePath);
                            ObjectOutputStream oos = new ObjectOutputStream(fos);
                            EnregistreurSerialisation enregistreur = new EnregistreurSerialisation(oos);
                            enregistreur.enregistrer(monde);
                            System.out.println("Partie sauvegardée avec succès.");
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    } else {
                        System.out.println("Aucun monde chargé à sauvegarder.");
                    }
                    break;

                case 4:
                    System.out.println("Indiquez le fichier de la partie à charger :");
                    scannerChargementPath = new Scanner(System.in);
                    String chargementPath = scannerChargementPath.nextLine();
                    try {
                        FileInputStream fis = new FileInputStream(chargementPath);
                        ObjectInputStream ois = new ObjectInputStream(fis);
                        LecteurSerialisation lecteur = new LecteurSerialisation(ois);
                        monde = lecteur.getMonde();
                        if (monde != null) {
                            System.out.println("Partie chargée avec succès : " + monde.getNom());
                            System.out.println(monde);
                        } else {
                            System.out.println("Échec du chargement de la partie.");
                        }
                    } catch (IOException | ClassNotFoundException e) {
                        e.printStackTrace();
                    }
                    break;

                case 5:
                    System.out.println("Au revoir !");
                    scannerChoixMenu.close();
                    System.exit(0);
                    break;
            }

        }

    }

}
