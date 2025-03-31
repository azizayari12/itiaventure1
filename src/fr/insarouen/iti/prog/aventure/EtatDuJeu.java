package fr.insarouen.iti.prog.aventure;

/**
 * L'énumération {@code EtatDuJeu} représente les différents états possibles du jeu.
 * Elle permet de décrire l'état global du jeu à un moment donné.
 * 
 * Les états possibles sont :
 * <ul>
 *   <li>ECHEC : Le jeu a échoué, le joueur a perdu.</li>
 *   <li>ENCOURS : Le jeu est en cours, il n'est ni terminé ni échoué.</li>
 *   <li>SUCCES : Le jeu est terminé avec succès, le joueur a gagné.</li>
 * </ul>
 */
public enum EtatDuJeu {ECHEC, ENCOURS,SUCCES}