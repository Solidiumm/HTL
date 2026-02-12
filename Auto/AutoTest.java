import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Classe-test AutoTest.
 *
 * @author  (votre nom)
 * @version (un numéro de version ou une date)
 *
 * Les classes-test sont documentées ici :
 * http://junit.sourceforge.net/javadoc/junit/framework/TestCase.html
 * et sont basées sur le document Š 2002 Robert A. Ballance intitulé
 * "JUnit: Unit Testing Framework".
 *
 * Les objets Test (et TestSuite) sont associés aux classes à tester
 * par la simple relation yyyTest (e.g. qu'un Test de la classe Name.java
 * se nommera NameTest.java); les deux se retrouvent dans le męme paquetage.
 * Les "engagements" (anglais : "fixture") forment un ensemble de conditions
 * qui sont vraies pour chaque méthode Test à exécuter.  Il peut y avoir
 * plus d'une méthode Test dans une classe Test; leur ensemble forme un
 * objet TestSuite.
 * BlueJ découvrira automatiquement (par introspection) les méthodes
 * Test de votre classe Test et générera la TestSuite conséquente.
 * Chaque appel d'une méthode Test sera précédé d'un appel de setUp(),
 * qui réalise les engagements, et suivi d'un appel à tearDown(), qui les
 * détruit.
 */
public class AutoTest
{
    // Définissez ici les variables d'instance nécessaires à vos engagements;
    // Vous pouvez également les saisir automatiquement du présentoir
    // à l'aide du menu contextuel "Présentoir --> Engagements".
    // Notez cependant que ce dernier ne peut saisir les objets primitifs
    // du présentoir (les objets sans constructeur, comme int, float, etc.).
    protected double fValeur1;
    protected double fValeur2;

    /**
     * Constructeur de la classe-test AutoTest
     */
    public AutoTest()
    {
    }

    /**
     * Met en place les engagements.
     *
     * Méthode appelée avant chaque appel de méthode de test.
     */
    @BeforeEach
    public void setUp() // throws java.lang.Exception
    {
        // Initialisez ici vos engagements
        fValeur1= 2.0;
        fValeur2= 3.0;
    }

    /**
     * Supprime les engagements
     *
     * Méthode appelée après chaque appel de méthode de test.
     */
    @AfterEach
    public void tearDown() // throws java.lang.Exception
    {
        //Libérez ici les ressources engagées par setUp()
    }
    
    
    // Test get Methoden
    @Test
    public void testGetName() {
        Auto auto1 = new Auto();
        assertEquals("Audi",auto1.getName());
    }
    
    @Test
    public void testGetEingenGewicht() {
        Auto auto1 = new Auto();
        assertEquals(2000,auto1.getEingenGewicht());
    }
    
    // Test set Methoden
    
    @Test
    public void testSetName() {
        Auto auto1 = new Auto();
        assertEquals("Audi",auto1.getName());
        auto1.setName("Toto");
        assertEquals("Toto",auto1.getName());
    }
    
    @Test
    public void testSetEingenGewicht() {
        Auto auto1 = new Auto();
        assertEquals(2000,auto1.getEingenGewicht());
        auto1.setEingenGewicht(1500);
        assertEquals(1500,auto1.getEingenGewicht());
    }
    
    @Test
    public void testAusteingenPersonNull() {
        Auto auto1 = new Auto();
        Person person1 = null;
        assertEquals(false,auto1.aussteigen(person1));
    }
    
    @Test
    public void testAussteingenFahrer() {
        Auto auto1 = new Auto();
        Person person1 = new Person();
        auto1.einsteigen(person1);
        assertEquals(true,auto1.aussteigen(person1));
    }
    
    @Test
    public void testAussteingenBeiFahrer() {
        Auto auto1 = new Auto();
        Person person1 = new Person();
        person1.setFuehrerschein(false);
        auto1.einsteigen(person1);
        assertEquals(true,auto1.aussteigen(person1));
    }
    
    @Test
    public void testAussteingenRueckbank() {
        Auto auto1 = new Auto();
        Person person1 = new Person();
        Person person2 = new Person();
        person1.setFuehrerschein(false);
        person2.setFuehrerschein(false);
        auto1.einsteigen(person1);
        auto1.einsteigen(person2);
        assertEquals(true,auto1.aussteigen(person2));
    }
    
    @Test
    public void testAussteingenPersonNichtImAuto() {
        Auto auto1 = new Auto();
        Person person1 = new Person();
        assertEquals(false,auto1.aussteigen(person1));
    }
    
    @Test
    public void testGesamtGewicht() {
        Auto auto1 = new Auto();
        Person person1 = new Person();
        auto1.einsteigen(person1);
        assertEquals(2080.0,auto1.gesamtGewicht());
    }
    
    @Test
    public void testEinsteigenPersonNull() {
        Auto auto1 = new Auto();
        Person person1 = null;
        assertEquals(false,auto1.einsteigen(person1));
    }
}