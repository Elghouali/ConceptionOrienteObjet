package Fabrique;

import Sauce.*;
import Fromage.*;
import Legumes.*;
import Moules.*;
import Pate.*;
import Poivrons.*;
import Fromage.Fromage;
import Legumes.Legumes;
import Moules.Moules;
import Pate.Pate;
import Poivrons.Poivrons;
import Sauce.Sauce;


public class FabriqueIngredientsPizzaStrasbourg implements FabriqueIngredientsPizza {

	 private Pate patePrototype = new PateSoufflee();
	    private Sauce saucePrototype = new SauceTomatesCerise();
	    private Fromage fromagePrototype = new Mozzarella();
//	    private Legumes legumesPrototype = new LegumesSaisonniers();
//	    private Poivrons poivronsPrototype = new PoivronsRouges();
	    private Moules moulesPrototype = new MoulesSurgeles();
	
    @Override
    public Pate creerPate() {
        return new PateSoufflee();
    }

    @Override
    public Sauce creerSauce() {
        return new SauceTomatesCerise();
    }

    @Override
    public Fromage creerFromage() {
        return new Mozzarella();
    }

    @Override
    public Legumes creerLegumes() {
        return null;
    }

    @Override
    public Poivrons creerPoivrons() {
        return null;
    }

    @Override
    public Moules creerMoules() {
        return new MoulesSurgeles();
    }
}
