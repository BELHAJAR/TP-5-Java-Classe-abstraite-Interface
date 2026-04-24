package classe_abstraite_et_Interface;
public class AbonnementJeux extends Abonnement {
	private int nbJeuxInclus ;
	private int heuresJeuParMois;
	public AbonnementJeux(String n,double prix,int nbP,int nbJeuxInclus ,int heuresJeuParMois) {
		super(n, prix,nbP);
		this.nbJeuxInclus=nbJeuxInclus;
		this.heuresJeuParMois=heuresJeuParMois;
	}
	@Override
	public  double calculerCoutMensuel() {
		double c = getprixBase();	
		if(nbJeuxInclus>=50) c+=25;
		if(heuresJeuParMois>40) c+=15;
		return c;
	}
	@Override
	public int calculerScoreSatisfaction() {
		int n=50;
		if (nbJeuxInclus>=30) n +=20;
		if (heuresJeuParMois>= 20) n +=20;
		if (getnbProfils()>= 2 ) n +=10;
		return Math.min(n,100);
	}

}
