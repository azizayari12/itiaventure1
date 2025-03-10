package fr.insarouen.iti.prog.aventure.elements.structure;

import org.junit.After;
import org.junit.Before;
import org.junit.Ignore;
import org.junit.Test;
import java.awt.Color;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.CoreMatchers.not;
import static org.hamcrest.Matchers.arrayContainingInAnyOrder;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.ITIAventureException;
import fr.insarouen.iti.prog.aventure.MondeException;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.EntiteDejaDansUnAutreMondeException;
import fr.insarouen.iti.prog.aventure.elements.ActivationImpossibleAvecObjetException;
import fr.insarouen.iti.prog.aventure.elements.ActivationImpossibleException;
import fr.insarouen.iti.prog.aventure.elements.Etat;
import java.util.Collection;


public class TestPorte{
    private Monde monde;
    private Piece piece1;
    private Piece piece2;
    private Porte porte12;
    private Objet objet1;
    @Before
    public void avantTest(){
        try{
            monde = new Monde("monde");
            piece1 = new Piece("piece1", monde);
            piece2 = new Piece("piece2", monde);
            porte12 = new Porte("porte12",monde,piece1,piece2);
            objet1 = new Objet("objet1",monde){
                @Override
                public boolean estDeplacable(){
                    return false;
                }
            };

        }catch (NomDEntiteDejaUtiliseDansLeMondeException e) {
            e.printStackTrace();

        }catch (EntiteDejaDansUnAutreMondeException e) {
            e.printStackTrace();

        }
    }
    @Test
    public void testGetPieceAutreCote(){
        assertThat(porte12.getPieceAutreCote(piece1), equalTo(piece2));
        assertThat(porte12.getPieceAutreCote(piece2), equalTo(piece1));
    }

    @Test
    public void testActivableAvec(){
        assertThat(porte12.activableAvec(objet1), is(false));
    }

    @Test
    public void testGetEtat(){
        assertThat(porte12.getEtat(), equalTo(Etat.FERME));   
    }

    @Test
    public void testActiver() throws ActivationImpossibleException{
        assertThat(porte12.getEtat(), equalTo(Etat.FERME));
        porte12.activer();
        assertThat(porte12.getEtat(), equalTo(Etat.OUVERT));    
    }

    @Test(expected = ActivationImpossibleAvecObjetException.class)
    public void testActiverAvec() throws ActivationImpossibleAvecObjetException,  ActivationImpossibleException{
        porte12.activerAvec(objet1);
    }


}


