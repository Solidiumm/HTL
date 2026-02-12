

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Classe-test TicketAutomatTest.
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
public class TicketAutomatTest
{
    // Définissez ici les variables d'instance nécessaires à vos engagements;
    // Vous pouvez également les saisir automatiquement du présentoir
    // à l'aide du menu contextuel "Présentoir --> Engagements".
    // Notez cependant que ce dernier ne peut saisir les objets primitifs
    // du présentoir (les objets sans constructeur, comme int, float, etc.).
    protected double fValeur1;
    protected double fValeur2;

    /**
     * Constructeur de la classe-test TicketAutomatTest
     */
    public TicketAutomatTest()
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
    
    @Test
    public void testEinverfenMethod() {
        TicketAutomat ticketAutomat1 = new TicketAutomat(30);
        ticketAutomat1.einwerfen(70);
        assertEquals(70,ticketAutomat1.getEingeworfenesGuthaben());
        
        
    }
    
    @Test
    public void testWechselGeldAuszaheln() {
        TicketAutomat ticketAutomat1 = new TicketAutomat(30);
        assertEquals(0,ticketAutomat1.wechselGeldAuszahlen());
    }
    
    @Test
    public void testWechselgeldAuszahlenOhneDrucken() {
        TicketAutomat ticketAutomat1 = new TicketAutomat(30);
        ticketAutomat1.einwerfen(70);
        ticketAutomat1.wechselGeldAuszahlen();
        assertEquals(0,ticketAutomat1.getEingeworfenesGuthaben());  
    }
    
    @Test
    public void testTicketDruckenNitchMoeglich() {
        TicketAutomat ticketAutomat1 = new TicketAutomat(30);
        ticketAutomat1.einwerfen(20);
        assertEquals(false,ticketAutomat1.ticketDrucken());
        
        
    }
    
    @Test
    public void testTicketDruckenMoeglich() {
        TicketAutomat ticketAutomat1 = new TicketAutomat(30);
        ticketAutomat1.einwerfen(40);
        assertEquals(true,ticketAutomat1.ticketDrucken());      
    }
    
    @Test
    public void testMehrTicketDruckenOhneVorherigeGesamt() {
        TicketAutomat ticketAutomat1 = new TicketAutomat(30);
        ticketAutomat1.einwerfen(100);
        ticketAutomat1.ticketDrucken();
        assertEquals(70,ticketAutomat1.getEingeworfenesGuthaben());
        assertEquals(30,ticketAutomat1.getGesamtEinnahmen());
        ticketAutomat1.ticketDrucken();
        assertEquals(40,ticketAutomat1.getEingeworfenesGuthaben());
        assertEquals(60,ticketAutomat1.getGesamtEinnahmen());
    }
    
    @Test
    public void testMehrTicketDruckenMitVorherigeGesamt() {
        TicketAutomat ticketAutomat1 = new TicketAutomat(30);
        ticketAutomat1.einwerfen(30);
        ticketAutomat1.ticketDrucken();
        ticketAutomat1.einwerfen(100);
        ticketAutomat1.ticketDrucken();
        assertEquals(70,ticketAutomat1.getEingeworfenesGuthaben());
        assertEquals(60,ticketAutomat1.getGesamtEinnahmen());
        ticketAutomat1.ticketDrucken();
        assertEquals(40,ticketAutomat1.getEingeworfenesGuthaben());
        assertEquals(90,ticketAutomat1.getGesamtEinnahmen());
    }
}