package fr.insarouen.iti.prog.aventure.elements;

/**
 * L'énumération {@code Etat} représente les différents états possibles d'un objet dans le jeu.
 * Ces états peuvent être utilisés pour décrire l'état d'un coffre, d'une porte ou de tout autre
 * objet susceptible de changer d'état au cours du jeu.
 * 
 * Les états possibles sont :
 * <ul>
 *   <li>FERME : L'objet est fermé.</li>
 *   <li>OUVERT : L'objet est ouvert.</li>
 *   <li>CASSE : L'objet est cassé.</li>
 *   <li>VERROUILLE : L'objet est verrouillé.</li>
 *   <li>DEVEROUILLE : L'objet est déverrouillé.</li>
 * </ul>
 */
public enum Etat {
    FERME, 
    OUVERT, 
    CASSE, 
    VERROUILLE, 
    DEVERROUILLE };

