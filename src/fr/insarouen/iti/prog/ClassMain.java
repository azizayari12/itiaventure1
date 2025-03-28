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
import java.io.FileNotFoundException;

public class ClassMain {

    private static Monde monde = null;

    public static void main(String[] args) {
        int selection = 0;
        Scanner scannerChoixMenu = null;
        
        while (selection != 5){
            selection = 0;
            while ((selection < 1) || (selection > 5)){
                afficherMenu();
                scannerChoixMenu = new Scanner(System.in);
                selection = scannerChoixMenu.nextInt();
            }
        
            switch (selection){
                case 1:
                    System.out.println("Work in process ...");
                    break;

                case 2:
                    chargementDescription();
                    break;

                case 3:
                    enregistrementSerialisation();
                    break;

                case 4:
                    chargementSerialisation();
                    break;

                case 5:
                    System.out.println("Au revoir !");
                    scannerChoixMenu.close();
                    System.exit(0);
                    break;
            }

        }

    }

    private static void afficherMenu(){
        System.out.println("                              * * * MENU PRICIPAL * * *                           ");
        System.out.println("╔════════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                                                                                ║");
        System.out.println("║          (1)                        Jouer                                      ║");
        System.out.println("║          (2)         Charger un fichier de description                         ║");
        System.out.println("║          (3)             Sauver la partie actuelle                             ║");
        System.out.println("║          (4)                   Charger une partie                              ║");
        System.out.println("║          (5)                       Quitter                                     ║");
        System.out.println("║                                                                                ║");
        System.out.println("╚════════════════════════════════════════════════════════════════════════════════╝");
        System.out.printf("                            Veuillez entrer votre choix : ");
    }

    private static void enregistrementSerialisation(){
        if (monde != null) {        
                        Scanner scannerSauvegardePath = null;
                        System.out.printf("Indiquez le fichier où sauvegarder la partie : ");
                        scannerSauvegardePath = new Scanner(System.in);
                        String sauvegardePath = scannerSauvegardePath.nextLine();
                        try {
                            FileOutputStream fos = new FileOutputStream(sauvegardePath);
                            ObjectOutputStream oos = new ObjectOutputStream(fos);
                            EnregistreurSerialisation enregistreur = new EnregistreurSerialisation(oos);
                            enregistreur.enregistrer(monde);
                            System.out.println("╔════════════════════════════════════════════════════════════════════════════════╗");
                            System.out.println("║                         Monde sauvegardé avec succès                           ║");     
                            System.out.println("╚════════════════════════════════════════════════════════════════════════════════╝");
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    } else {
                        System.out.println("╔════════════════════════════════════════════════════════════════════════════════╗");
                        System.out.println("║                       !!!!Aucun monde a sauvegarder!!!!                        ║");     
                        System.out.println("╚════════════════════════════════════════════════════════════════════════════════╝");
                    }
    }

    private static void chargementDescription(){
        Scanner scannerFicPath = null;
        System.out.printf("Indiquez le fichier de description à charger : ");
        scannerFicPath = new Scanner(System.in);
        String path = scannerFicPath.nextLine();
        try {
            FileReader reader = new FileReader(path);
            LecteurDescription lecteur = new LecteurDescription(reader);
            monde = lecteur.getMonde();
            System.out.println("╔════════════════════════════════════════════════════════════════════════════════╗");
            System.out.println("║                         Monde chargé avec succès                               ║");     
            System.out.println("╚════════════════════════════════════════════════════════════════════════════════╝");
            System.out.println(monde);
        }catch (FileNotFoundException e){
            System.out.println("╔════════════════════════════════════════════════════════════════════════════════╗");
            System.out.println("║                       !!!!Aucun fichier de ce nom!!!!                          ║");     
            System.out.println("╚════════════════════════════════════════════════════════════════════════════════╝");
        } catch (IOException | NomDEntiteDejaUtiliseDansLeMondeException e) {
            e.printStackTrace();
        }
    }

    private static void chargementSerialisation(){
        Scanner scannerChargementPath = null;
        System.out.printf("Indiquez le fichier de la partie à charger : ");
        scannerChargementPath = new Scanner(System.in);
        String chargementPath = scannerChargementPath.nextLine();
        try {
            FileInputStream fis = new FileInputStream(chargementPath);
            ObjectInputStream ois = new ObjectInputStream(fis);
            LecteurSerialisation lecteur = new LecteurSerialisation(ois);
            monde = lecteur.getMonde();
            if (monde != null) {
                System.out.println("╔════════════════════════════════════════════════════════════════════════════════╗");
                System.out.println("║                         Monde chargé avec succès                               ║");     
                System.out.println("╚════════════════════════════════════════════════════════════════════════════════╝");
                System.out.println(monde);
            } else {
                System.out.println("Échec du chargement de la partie.");
            }
        }catch (FileNotFoundException e){
            System.out.println("╔════════════════════════════════════════════════════════════════════════════════╗");
            System.out.println("║                       !!!!Aucun fichier de ce nom!!!!                          ║");     
            System.out.println("╚════════════════════════════════════════════════════════════════════════════════╝");
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

}
