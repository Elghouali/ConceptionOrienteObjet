package Fabrique;

import Fromage.Fromage;
import Legumes.Legumes;
import Moules.Moules;
import Pate.Pate;
import Poivrons.Poivrons;
import Sauce.*;

public interface FabriqueIngredientsPizza {
    Pate creerPate();
    Sauce creerSauce();
    Fromage creerFromage();
    Legumes creerLegumes();
    Poivrons creerPoivrons();
    Moules creerMoules();
}
