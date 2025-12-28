package Client;
import Fabrique.*;
import Fromage.Fromage;
import Fromage.ParmigianoReggiano;
import Legumes.Legumes;
import Moules.Moules;
import Moules.MoulesFraiches;
import Pate.Pate;
import Pate.PateSoufflee;
import Poivrons.Poivrons;
import Sauce.Sauce;
import Sauce.SauceMarinara;

public class PizzeriaBrest {

    private final FabriqueIngredientsPizza fabrique;
    private Pate pate;
    private Sauce sauce;
    private Fromage fromage;
//    private Legumes legumes;
//    private Poivrons poivrons;
    private Moules moules;


    public PizzeriaBrest() {
        this.fabrique = new FabriqueIngredientsPizzaBrest();
        this.pate = new PateSoufflee();
        this.sauce =  new SauceMarinara();
        this.fromage = new ParmigianoReggiano();
//        this.legumes = legumes;
//        this.poivrons = new MoulesFraiches();;
        this.moules = new MoulesFraiches();
    }

    public void creerPizza() {
        System.out.println("Création d’une pizza à Brest...");
        fabrique.creerPate();
        fabrique.creerSauce();
        fabrique.creerFromage();
        fabrique.creerMoules();
    }
}
