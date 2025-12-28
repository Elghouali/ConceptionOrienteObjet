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

//Fabrique Concrète pour Brest
public class FabriqueIngredientsPizzaBrest implements FabriqueIngredientsPizza {
	 private Pate patePrototype = new PateFine();
	    private Sauce saucePrototype = new SauceMarinara();
	    private Fromage fromagePrototype = new ParmigianoReggiano();
//	    private Legumes legumesPrototype = new LegumesSaisonniers();
//	    private Poivrons poivronsPrototype = new PoivronsRouges();
	    private Moules moulesPrototype = new MoulesFraiches();

    @Override
    public Pate creerPate() {
        return new PateFine();
    }

    @Override
    public Sauce creerSauce() {
        return new SauceMarinara();
    }

    @Override
    public Fromage creerFromage() {
        return new ParmigianoReggiano();
    }

    @Override
    public Legumes creerLegumes() {
        return null; // Légumes non définis dans le diagramme
    }

    @Override
    public Poivrons creerPoivrons() {
        return null; // Poivrons non définis dans le diagramme
    }

    @Override
    public Moules creerMoules() {
        return new MoulesFraiches();
    }
}
