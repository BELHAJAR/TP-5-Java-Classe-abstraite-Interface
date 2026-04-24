package classe_abstraite_et_Interface;
public class AbonnementVedio extends Abonnement implements Reducible {
	private boolean optionHD;
	private boolean option4K;
	public AbonnementVedio(String n,double prix,int nbP,boolean optionHD,boolean option4K) {
		super( n, prix,nbP);
		this.optionHD=optionHD;
		this.option4K=option4K;
	}
	@Override
	public  double calculerCoutMensuel() {
		double c = getprixBase();
		if (optionHD) c +=10;
		if (option4K) c +=20;	
		return c;	
	}
	@Override
	public int calculerScoreSatisfaction() {
		int n=60;
		if (optionHD) n +=10;
		if (option4K) n +=20;
		if (getnbProfils()>=4 ) n +=10;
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



