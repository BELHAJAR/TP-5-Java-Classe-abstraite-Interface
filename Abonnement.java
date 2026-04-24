package classe_abstraite_et_Interface;
public abstract class Abonnement {
	private String nom;
	private double prixBase;
	private int nbProfils;
	public Abonnement(String n,double prix,int nbP) {
		this.nom=n;
		this.prixBase=(prix>=0) ? prix:50;
		this.nbProfils=(nbP>=0) ? nbP : 1;
	}
	public String getNom() {
		return nom;
	}
	public void SetNom(String n) {
		this.nom=n;	
	}
	public double getprixBase() {
		return prixBase;
	}
	public void SetprixBase(double prix) {
		this.prixBase=(prix>=0) ? prix:50;
	}
	public int getnbProfils() {
		return nbProfils;
	}
	public void setnbProfils(int nbP) {
		this.nbProfils=(nbP>=0) ? nbP : 1;
	}
	public boolean estPartageFamilial() {
		return nbProfils>=3;
	}
	public void afficherInfos() {
		System.out.println("Nom"+nom);
		System.out.println("Prix de base"+prixBase);
		System.out.println("Nom"+nbProfils);
		System.out.println("Partage familial"+estPartageFamilial());
	}
	public abstract double calculerCoutMensuel();
	public abstract int calculerScoreSatisfaction();
}
