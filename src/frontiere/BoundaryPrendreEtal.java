package frontiere;

import controleur.ControlPrendreEtal;

public class BoundaryPrendreEtal {
	private ControlPrendreEtal controlPrendreEtal;

	public BoundaryPrendreEtal(ControlPrendreEtal controlChercherEtal) {
		this.controlPrendreEtal = controlChercherEtal;
	}

	public void prendreEtal(String nomVendeur) {
		boolean NomVendeurConnu = controlPrendreEtal.verifierIdentite(nomVendeur);
		if(!NomVendeurConnu) {
			System.out.println("Je suis desolee " + nomVendeur + " , mais il faut etre un habitant de notre dillage pour commancer ici.");
		}
		else {
			System.out.println("Bonjour " + nomVendeur + " ,  je vais regarder si je peux vous trover un etal.");
			boolean etalDisponible = controlPrendreEtal.resteEtals();
			if(!etalDisponible) {
				System.out.println("Desolee " + nomVendeur + " ,  je n'ai pas plus d'etal qui ne sont pas deja occupee.");
			}
			else {
				installerVendeur(nomVendeur);
			}
			
			
		}
	}

	private void installerVendeur(String nomVendeur) {
		System.out.println("C'est parfait, il me reste un étal pour vous !");
		System.out.println("Il me faudrait quelques renseignements :");
		String produit = Clavier.entrerChaine("Quel produit souhaitez-vous vendre ?");
		int nbProduit = Clavier.entrerEntier("Combien souhaitez-vous en vendre?");
		int numeroEtal = controlPrendreEtal.prendreEtal(nomVendeur, produit, nbProduit);
		if(numeroEtal != -1) {
			System.out.println("Le vendeur " + nomVendeur + " s'est installé à l'étal n°" + (numeroEtal + 1));
		}
	}
}
