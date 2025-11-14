package controleur;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import personnages.Chef;
import personnages.Gaulois;
import villagegaulois.Etal;
import villagegaulois.Village;

import static org.junit.jupiter.api.Assertions.*;

class ControlAcheterProduitTest {

    private Village village;
    private ControlTrouverEtalVendeur controlTrouverEtalVendeur;
    private ControlVerifierIdentite controlVerifierIdentite;
    private ControlAcheterProduit controlAcheterProduit;
    private Chef abraracourcix;

    @BeforeEach
    void initialiserSituation() {
        village = new Village("le village des irréductibles", 10, 5);
        abraracourcix = new Chef("Abraracourcix", 10, village);
        village.setChef(abraracourcix);

        Gaulois bonemine = new Gaulois("Bonemine", 5);
        village.ajouterHabitant(bonemine);
        Gaulois panoramix = new Gaulois("Panoramix", 8);
        village.ajouterHabitant(panoramix);
        Gaulois obelix = new Gaulois("Obélix", 15);
        village.ajouterHabitant(obelix);

        controlTrouverEtalVendeur = new ControlTrouverEtalVendeur(village);
        controlVerifierIdentite = new ControlVerifierIdentite(village);
        controlAcheterProduit = new ControlAcheterProduit(
                controlVerifierIdentite,
                controlTrouverEtalVendeur,
                village);
    }

    @Test
    void testControlEmmenager() {
        assertNotNull(controlAcheterProduit, "Constructeur ne renvoie pas null");
    }
    
    @Test
    void testVerifierNom() {
    	assertTrue(controlAcheterProduit.verifierNom("Bonemine"));
    	assertFalse(controlAcheterProduit.verifierNom("Existe pas"));
    }
    
    @Test
    void testAcheterProduit() {
    	Etal etal = new Etal();
    	etal.occuperEtal(abraracourcix, "Banana", 10);
    	Etal etal1 = null;
    	assertEquals(etal1, null);
    	assertEquals(3, etal.acheterProduit(3));
        assertEquals(-1, controlAcheterProduit.acheterProduit("Inconnu", 3));
    }


}