package fr.insarouen.iti.prog.aventure.elements;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

import fr.insarouen.iti.prog.aventure.elements.vivants.TestVivant;

@RunWith(Suite.class)
@SuiteClasses({
    TestEntite.class,
    TestVivant.class
})

public class AllTestsElements {}