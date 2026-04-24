package classe_abstraite_et_Interface;

public class TestAbonnements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Abonnement[] ab =new Abonnement[3];
		ab[0] = new AbonnementVedio("Netflix",80,4,true,true);
		ab[1] = new AbonnementMusique("Spotify", 60, 2, 25, true);
		ab[2] = new AbonnementJeux("GamePass",70, 1, 60,45);
		System.out.println("+++++++++++++INFORMATION+++++++++++++");
		for(Abonnement a:ab) {
			a.afficherInfos();
			System.out.println("Cout : " + a.calculerCoutMensuel());
			System.out.println("Score : " + a.calculerScoreSatisfaction());
			System.out.println("_____________________");
			
		}
		System.out.println("+++++++++++Test réduction++++++++++++");
		Reducible[] red= new Reducible [2];
		red[0] = (Reducible)ab[0];
		red[1] = (Reducible)ab[1];
		double[] reduction = {20,50};
		for(double r : reduction) {
			System.out.println("redection : " + r + " % ");
			for(Reducible re: red) {
				System.out.println("Cout apres réduction : " + re.AppliquerReduction(r));
				
			}
		}

	}
}
