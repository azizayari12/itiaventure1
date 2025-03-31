package fr.insarouen.iti.prog.aventure.elements.vivants;

import fr.insarouen.iti.prog.aventure.ITIAventureException;
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.elements.ActivationException;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.elements.objets.ObjetNonDeplacableException;
import fr.insarouen.iti.prog.aventure.elements.structure.ObjetAbsentDeLaPieceException;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.structure.PorteFermeException;
import fr.insarouen.iti.prog.aventure.elements.structure.PorteInexistanteDansLaPieceException;
import java.util.List;
import java.util.Arrays;
import java.util.stream.Collectors;
import java.lang.reflect.Method;
import java.lang.reflect.InvocationTargetException;

public class JoueurHumain extends Vivant {

    private String ordre;

    public JoueurHumain(String nom, Monde monde, int pointsVie, int pointsForce, Piece piece, Objet... objets) throws NomDEntiteDejaUtiliseDansLeMondeException {
	    super(nom, monde, pointsVie, pointsForce, piece, objets);
    }

    public String getOrdre() {
	    return this.ordre;
    }

    public void setOrdre(String ordre) {
	    this.ordre = ordre;
    }
    
    private void commandePrendre(String nomObjet) throws ObjetNonDeplacableException, ObjetAbsentDeLaPieceException {
	    this.prendre(nomObjet);
    }

    private void commandePoser(String nomObjet) throws ObjetNonPossedeParLeVivantException {
	    this.deposer(nomObjet);
    }

    private void commandeFranchir(String nomPorte) throws PorteFermeException, PorteInexistanteDansLaPieceException {
	    this.franchir(nomPorte);
    }

    private void commandeOuvrirPorte(String nomPorte) throws ActivationException, PorteInexistanteDansLaPieceException {
        if (!this.getPiece().aLaPorte(nomPorte))
            throw new PorteInexistanteDansLaPieceException(String.format("%s ne possède pas %s", this.getPiece().getNom(), nomPorte));
        this.getPiece().getPorte(nomPorte).activer();
    }

    private void commandeOuvrirPorte(String nomPorte, String nomObjet) throws ActivationException, PorteInexistanteDansLaPieceException, ObjetNonPossedeParLeVivantException {
        if (!this.possede(nomObjet))
            throw new ObjetNonPossedeParLeVivantException(String.format("%s ne possède pas %s", this.getNom(), nomObjet));
        if (!this.getPiece().aLaPorte(nomPorte))
            throw new PorteInexistanteDansLaPieceException(String.format("%s ne possède pas %s", this.getPiece().getNom(), nomPorte));
        this.getPiece().getPorte(nomPorte).activerAvec(this.getObjet(nomObjet));
    }

    @Override
    public void executer() throws ITIAventureException {
        String[] tokens = this.ordre.split(" ");
        String commande = "commande" + tokens[0];

        List<String> tokensFiltres = Arrays.stream(tokens)
                                        .filter(token -> !token.equalsIgnoreCase("avec"))
                                        .collect(Collectors.toList());

        String[] parametres = new String[tokensFiltres.size() - 1];
        tokensFiltres.subList(1, tokensFiltres.size()).toArray(parametres);

        Class<?>[] tabString = new Class[parametres.length];
        Arrays.fill(tabString, String.class);
        try {
            Method methode = this.getClass().getDeclaredMethod(commande, tabString);
            methode.invoke(this, (Object[]) parametres); 
        } catch (InvocationTargetException e) {
            throw (ITIAventureException) e.getCause();
        } catch (Exception e){
            throw new CommandeImpossiblePourLeVivantException("L'ordre est impossible à executer :" + this.ordre);
        }
    }

}