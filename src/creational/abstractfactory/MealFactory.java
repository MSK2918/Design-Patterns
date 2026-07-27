package creational.abstractfactory;


// Parent Factory that produces burgers and garlic breads from different factories (BurgerKing, McDonald)
// Abstract factory
public interface MealFactory {
    Burger createBurger(String size);
    GarlicBread createGarlicBread(String size);
}

// abstract product
interface Burger {
    void prepare();
}


// abstract product
interface GarlicBread {
    void prepare();
}



// Burger King Factory that produces burgers of different sizes
// Concrete Factory
class BurgerKingFactory implements MealFactory {

    @Override
    public Burger createBurger(String size) {
        if (size.equals("small"))
            return new BurgerKingSmallBurger();
        else
            return new BurgerKingMediumBurger();
    }

    @Override
    public GarlicBread createGarlicBread(String size) {
        if (size.equals("small"))
            return new BurgerKingSmallGarlicBread();
        else
            return new BurgerKingMediumGarlicBread();
    }
}

// McDonald Factory that produces burgers of different sizes
// Concrete Factory
class McDonaldFactory implements MealFactory {

    @Override
    public Burger createBurger(String size) {
        if (size.equals("small"))
            return new McDonaldSmallBurger();
        else
            return new McDonaldMediumBurger();
    }

    @Override
    public GarlicBread createGarlicBread(String size) {
        if(size.equals("small"))
            return new McDonaldSmallGarlicBread();
        else
            return new McDonaldMediumGarlicBread();
    }
}






// BURGERS
// Preparing small size burger king burger
// Concrete Product
class BurgerKingSmallBurger implements Burger {

    @Override
    public void prepare() {
        System.out.println("Small : Preparing Burger King Burger...");
    }
}

// Preparing medium size burger king burger
// Concrete Product
class BurgerKingMediumBurger implements Burger {

    @Override
    public void prepare() {
        System.out.println("Medium : Preparing Burger King Burger...");
    }
}


// Preparing small size MCDonald burger
// Concrete Product
class McDonaldSmallBurger implements Burger {

    @Override
    public void prepare() {
        System.out.println("Small : Preparing McDonald Burger...");
    }
}


// Preparing medium size MCDonald burger
// Concrete Product
class McDonaldMediumBurger implements Burger {

    @Override
    public void prepare() {
        System.out.println("Medium : Preparing McDonald Burger...");
    }
}

// GARLIC BREAD


// Burger King
// Concrete Product
class BurgerKingSmallGarlicBread implements GarlicBread {

    @Override
    public void prepare() {
        System.out.println("Small : preparing Burger King garlic bread");
    }
}

// Concrete Product
class BurgerKingMediumGarlicBread implements GarlicBread {

    @Override
    public void prepare() {
        System.out.println("Medium : preparing Burger King garlic bread");
    }
}


// McDonald King
// Concrete Product
class McDonaldSmallGarlicBread implements GarlicBread {

    @Override
    public void prepare() {
        System.out.println("Small : preparing McDonald garlic bread");
    }
}

// Concrete Product
class McDonaldMediumGarlicBread implements GarlicBread {

    @Override
    public void prepare() {
        System.out.println("Medium : preparing McDonald garlic bread");
    }
}