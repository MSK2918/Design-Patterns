package creational.prototype.scratch;

// this will have clone method for cloning objects
// this Weapon acts as Cloneable marker interface (has no methods)
// if a class implements this interface than this class can use clone() method object class
abstract class Weapon {
    public String color;

    public Weapon () {

    }

    public Weapon (Weapon prototype) {
        this.color = prototype.color;
    }

    public abstract Weapon clone();
}

class Ak47 extends Weapon {
    public int accuracy;

    public Ak47 () {

    }

    public Ak47 (Ak47 ak47) {
        super(ak47); // set color by calling constructor of super class i.e. Weapon
        this.accuracy = ak47.accuracy;
    }

    @Override
    public Weapon clone() {
        return new Ak47(this); // return current object
    }
}

