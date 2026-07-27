package structural.decorator;

interface ICharacter {
    String getAbilities();
}

// Mario Character
class Mario implements ICharacter {

    @Override
    public String getAbilities() {
        return "Mario"; // return simple character
    }
}

// now create decorator that will be responsible for enhancing Mario skills
abstract class ICharacterDecorator implements ICharacter {
    protected ICharacter character;

    public ICharacterDecorator(ICharacter character) {
        this.character = character;
    }

}

// Height up ability with basic ability
class HeightUpDecorator extends ICharacterDecorator {

    public HeightUpDecorator(ICharacter character) {
        super(character);
    }

    @Override
    public String getAbilities() {
        return character.getAbilities() + " with HeightUp";
    }
}

class GunPowerDecorator extends ICharacterDecorator {

    public GunPowerDecorator(ICharacter character) {
        super(character);
    }

    @Override
    public String getAbilities() {
        return character.getAbilities() + " with Gun";
    }
}


class StarPowerDecorator extends ICharacterDecorator {

    public StarPowerDecorator(ICharacter character) {
        super(character);
    }

    @Override
    public String getAbilities() {
        return character.getAbilities() + " with Star";
    }
}


public class DecoratorClient {

    public static void process() {
        // create basic Mario character with no-ability
        ICharacter mario = new Mario();
        System.out.println("Basic character : "+ mario.getAbilities());

        // now enhance mario with new skills

        mario = new HeightUpDecorator(mario);
        System.out.println("After Height Up : "+ mario.getAbilities());

        mario = new GunPowerDecorator(mario);
        System.out.println("After Gun Power : "+ mario.getAbilities());

        mario = new StarPowerDecorator(mario);
        System.out.println("After Start Power : "+ mario.getAbilities());
    }

}
