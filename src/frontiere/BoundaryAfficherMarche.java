package frontiere;

import controleur.ControlAfficherMarche;

public class BoundaryAfficherMarche {
	private ControlAfficherMarche controlAfficherMarche;

	public BoundaryAfficherMarche(ControlAfficherMarche controlAfficherMarche) {
		this.controlAfficherMarche = controlAfficherMarche;
	}

	public void afficherMarche(String nomAcheteur) {
		String[] infosMarche = controlAfficherMarche.donnerInfosMarche();
		if(infosMarche.length == 0) {
			System.out.print("Le marché est vide, revenez plus tard.");
		}
		else {
			System.out.print(nomAcheteur + "vous trouvez au marché.");
			for(int i=0; i < infosMarche.length - 1; i++ ) {
				String vendeur = infosMarche[i];
				i++;
				String quantite = infosMarche[i];
				i++;
				String produit = infosMarche[i];
				System.out.print("-" + vendeur + " qui vend " + quantite + " " + produit);
			}
		}
	}
}
