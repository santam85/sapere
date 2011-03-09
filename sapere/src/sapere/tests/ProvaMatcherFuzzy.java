package sapere.tests;

import sapere.controller.reactionmanager.FuzzyDLReagentsMatcher;
import sapere.controller.reactionmanager.ReagentsMatcher;
import sapere.controller.space.Space;
import sapere.controller.space.SpaceException;
import sapere.model.Lsa;
import sapere.model.LsaFactory;
import sapere.model.reaction.LsaPropertyValue;
import sapere.model.reaction.MarkovianRate;
import sapere.model.reaction.MeanScoreFunction;
import sapere.model.reaction.Product;
import sapere.model.reaction.ProductType;
import sapere.model.reaction.Property;
import sapere.model.reaction.PropertyValue;
import sapere.model.reaction.Reaction;
import sapere.model.reaction.Reagent;
import sapere.model.reaction.SinglePropertyValue;
import sapere.model.reaction.TotalScore;
import sapere.model.reaction.VarPropertyValue;

public class ProvaMatcherFuzzy {

	/**
	 * @param args
	 */
	public static void main(String[] args) {

		ReagentsMatcher m = new FuzzyDLReagentsMatcher();
		
		Reaction r1 = new Reaction(new MarkovianRate(0.8),new MeanScoreFunction());
		Reagent re1 = new Reagent("d","Sport",r1);
			Property p1 = new Property("teamsize",re1);
			PropertyValue p1v = new VarPropertyValue("S",r1);
			p1.setValue(p1v);
		re1.addProperty(p1);

		r1.addReagent(re1);
		
		Product pr1 = new Product(ProductType.New,"r","","","",r1);
			pr1.addProperty(new Property("item",new LsaPropertyValue("d")));
			pr1.addProperty(new Property("rating",new SinglePropertyValue("*****")));
			
		r1.addProduct(pr1);
		
		Lsa lsa1 = LsaFactory.getInstance().createLsaFromProlog("Basket(teamsize(5)");
		Lsa lsa2 = LsaFactory.getInstance().createLsaFromProlog("Subbuteo(teamsize(1)");
		
		try {
			Space.getInstance().inject(lsa1);
			Space.getInstance().inject(lsa2);
		} catch (SpaceException e) {
			e.printStackTrace();
		}
			
		System.out.println("space: "+Space.getInstance());
		System.out.println("reaction: "+r1);

		Lsa[] l = new Lsa[]{lsa1,lsa2};
		
		for(TotalScore r:m.score(l, r1, 0.0)){
			System.out.println("-----");
			
			System.out.println("lsaid: "+java.util.Arrays.toString(r.candidates));
			System.out.println("score: "+r.score);
			System.out.println("trans: "+r.transaction);
		}
	}
}
