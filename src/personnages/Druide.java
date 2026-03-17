package personnages;

public class Druide {
	private String nom;
	private int force;
	private Chaudron chaudron;
	
	public Druide(String nom, int force) {
		this.nom = nom;
		this.force = force;
		this.chaudron= new Chaudron();
	}

	public String getNom() {
		return nom;
	}
	
	public void parler(String texte) {
		System.out.println(prendreParole() + "\"" + texte + "\"");
	}

	private String prendreParole() {
		return "Le Druide " + nom + " : ";
	}
	
	public void fabriquerPotion(int quantite, int forcePotion) {
		chaudron.remplirChaudron(quantite, forcePotion);
		parler("Jai concocté "+ quantite+ " doses de potion magique. Elle a une force de "+ forcePotion+ " ." );
	}
	
	public void boosterGaulois(Gaulois gaulois) {
		if (chaudron.resterPotion()) {
			if(gaulois.getNom().equals("Obélix")) {
				parler("Non, "+ gaulois.getNom()+" Et tu le sais très bien!");
			}
			else {
				int forcePotion= chaudron.prendreLouche();
				parler("Tiens "+ gaulois.getNom() + " un peu de potion magique.");
				gaulois.boirePotion(forcePotion);
			}
			
		}
		else {
			parler("Désolé " + gaulois.getNom()+ " il n'y a plus une seule goutte de potion.");
		}
	}
	
}
