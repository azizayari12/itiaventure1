package fr.insarouen.iti.prog.aventure.elements.vivants;

import fr.insarouen.iti.prog.aventure.elements.Monde;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;


import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.EntiteDejaDansUnAutreMondeException;
import fr.insarouen.iti.prog.aventure.elements.structure.VivantAbsentDeLaPieceException;

import org.junit.Test;
import org.junit.Before;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.not;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;


public class TestEntite{

    private Vivant vivant1;
    private Objet objet1;
    private Objet objet2;
    private Monde monde1;


    @Before
    public void avantTest(){
        try{

            monde1 = new Monde("monde1");
            piece1 = new Piece("piece1",monde1);
            objet1 = new Objet("objet1", monde1);
            objet2 = new Objet("objet2", monde1);
            vivant1 = new Vivant("vivant1",monde1,100,100,piece1,objet1);


        }catch (NomDEntiteDejaUtiliseDansLeMondeException e) {
            e.printStackTrace();

        }catch (EntiteDejaDansUnAutreMondeException e) {
            e.printStackTrace();

        }catch (VivantAbsentDeLaPieceException e) {
            e.printStackTrace();

        }

    }

    @Test
    public void testGetObjets(){
        assertThat(vivant1.getObjets(),ArrayContainingInAnyOrder(objet1));
    }

    @Test
    public void testPrendre(){
        vivant1.prendre(objet2);
        assertThat(vivant1.getObjets(),ArrayContainingInAnyOrder(objet2));
    }




}