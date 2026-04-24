package classe_abstraite_et_Interface;
public class AbonnementMusique extends Abonnement implements Reducible {
	private int nbPlaylist;
	private boolean optionOffline;
	public AbonnementMusique(String n,double prix,int nbP,int nbPlaylist,boolean optionOffline) {
		super( n, prix, nbP);
		this.nbPlaylist=nbPlaylist;
		this.optionOffline=optionOffline;
	}
	@Override
	public  double calculerCoutMensuel() {
		double c = getprixBase();
		if(optionOffline) {
			c=c+15;
		}
		return c;
	}
	@Override
	public int calculerScoreSatisfaction() {
		int n=50;		
		if (nbPlaylist>20) n +=20;
		if (optionOffline) n +=20;
		if (getnbProfils()>1 ) n +=10;
		return Math.min(n,100);
	}	
	@Override
	public boolean EstEligibleReduction(double pourcentage){
		return pourcentage <= 30 ;
	}
	@Override
	public double AppliquerReduction (double  pourcentage){
		if(!EstEligibleReduction(pourcentage)) {
			return calculerCoutMensuel();		
		}
		return calculerCoutMensuel()*(1-pourcentage/100);
	}

}
